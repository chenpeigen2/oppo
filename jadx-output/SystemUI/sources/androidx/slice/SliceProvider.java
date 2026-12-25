package androidx.slice;

import android.app.PendingIntent;
import android.app.slice.SliceManager;
import android.app.slice.SliceSpec;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Process;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.ArraySet;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import androidx.core.app.CoreComponentFactory;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.Slice;
import androidx.slice.SliceConvert;
import androidx.slice.SliceProvider;
import androidx.slice.compat.CompatPermissionManager;
import androidx.slice.compat.SliceProviderCompat;
import com.android.systemui.R;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SliceProvider extends ContentProvider implements CoreComponentFactory.CompatWrapped {
    private static final boolean DEBUG = false;
    private static final String TAG = "SliceProvider";
    private static Clock sClock;
    private static Set<SliceSpec> sSpecs;
    private String[] mAuthorities;
    private String mAuthority;
    private final String[] mAutoGrantPermissions;
    private SliceProviderCompat mCompat;
    private final Object mCompatLock;
    private Context mContext;
    private List<Uri> mPinnedSliceUris;
    private final Object mPinnedSliceUrisLock;

    public SliceProvider() {
        this.mContext = null;
        this.mCompatLock = new Object();
        this.mPinnedSliceUrisLock = new Object();
        this.mAutoGrantPermissions = new String[0];
    }

    private static PendingIntent createPermissionIntent(Context context, Uri uri, String str) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context.getPackageName(), "androidx.slice.compat.SlicePermissionActivity"));
        intent.putExtra("slice_uri", uri);
        intent.putExtra("pkg", str);
        intent.putExtra("provider_pkg", context.getPackageName());
        intent.setData(uri.buildUpon().appendQueryParameter("package", str).build());
        return PendingIntent.getActivity(context, 0, intent, 67108864);
    }

    private static String getAuthorityWithoutUserId(String str) {
        if (str == null) {
            return null;
        }
        return str.substring(str.lastIndexOf(64) + 1);
    }

    public static Clock getClock() {
        return sClock;
    }

    public static Set<SliceSpec> getCurrentSpecs() {
        return sSpecs;
    }

    private static CharSequence getPermissionString(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        try {
            return context.getString(R.string.abc_slices_permission_request, packageManager.getApplicationInfo(str, 0).loadLabel(packageManager), context.getApplicationInfo().loadLabel(packageManager));
        } catch (PackageManager.NameNotFoundException e) {
            Status$$ExternalSyntheticBUOutline0.m("Unknown calling app", e);
            return null;
        }
    }

    private SliceProviderCompat getSliceProviderCompat() {
        synchronized (this.mCompatLock) {
            try {
                if (this.mCompat == null) {
                    onCreatePermissionManager(this.mAutoGrantPermissions);
                    this.mCompat = new SliceProviderCompat(this, getContext());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.mCompat;
    }

    private boolean matchesOurAuthorities(String str) {
        String str2 = this.mAuthority;
        if (str2 != null) {
            return str2.equals(str);
        }
        String[] strArr = this.mAuthorities;
        if (strArr != null) {
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                if (this.mAuthorities[i].equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void setAuthorities(String str) {
        if (str != null) {
            if (str.indexOf(59) == -1) {
                this.mAuthority = str;
                this.mAuthorities = null;
            } else {
                this.mAuthority = null;
                this.mAuthorities = str.split(";");
            }
        }
    }

    public static void setClock(Clock clock) {
        sClock = clock;
    }

    public static void setSpecs(Set<SliceSpec> set) {
        sSpecs = set;
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (this.mContext == null) {
            this.mContext = context;
            if (providerInfo != null) {
                setAuthorities(providerInfo.authority);
            }
        }
    }

    @Override // android.content.ContentProvider
    public final int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri canonicalize(Uri uri) {
        return null;
    }

    public Slice createPermissionSlice(Uri uri, String str) {
        Context context = getContext();
        PendingIntent pendingIntentOnCreatePermissionRequest = onCreatePermissionRequest(uri, str);
        if (pendingIntentOnCreatePermissionRequest == null) {
            pendingIntentOnCreatePermissionRequest = createPermissionIntent(context, uri, str);
        }
        Slice.Builder builder = new Slice.Builder(uri);
        Slice.Builder builder2 = new Slice.Builder(builder);
        builder2.addIcon(IconCompat.createWithResource(R.drawable.abc_ic_permission, context), (String) null, new String[0]);
        List listAsList = Arrays.asList(ItemInfo.KEY_TITLE, "shortcut");
        builder2.addHints((String[]) listAsList.toArray(new String[listAsList.size()]));
        builder2.addAction(pendingIntentOnCreatePermissionRequest, new Slice.Builder(builder).build(), null);
        TypedValue typedValue = new TypedValue();
        new ContextThemeWrapper(context, android.R.style.Theme.DeviceDefault.Light).getTheme().resolveAttribute(android.R.attr.colorAccent, typedValue, true);
        int i = typedValue.data;
        Slice.Builder builder3 = new Slice.Builder(uri.buildUpon().appendPath("permission").build());
        builder3.addIcon(IconCompat.createWithResource(R.drawable.abc_ic_arrow_forward, context), (String) null, new String[0]);
        builder3.addText(getPermissionString(context, str), null, new String[0]);
        builder3.addInt(LauncherMessenger.KEY_COLOR, i, new String[0]);
        builder3.addSubSlice(builder2.build(), null);
        builder.addSubSlice(builder3.build(), null);
        List listAsList2 = Arrays.asList("permission_request");
        builder.addHints((String[]) listAsList2.toArray(new String[listAsList2.size()]));
        return builder.build();
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public List<Uri> getPinnedSlices() {
        synchronized (this.mPinnedSliceUrisLock) {
            try {
                if (this.mPinnedSliceUris == null) {
                    android.app.slice.SliceManager sliceManager = (android.app.slice.SliceManager) getContext().getSystemService(android.app.slice.SliceManager.class);
                    SliceManagerWrapper sliceManagerWrapper = new SliceManagerWrapper();
                    sliceManagerWrapper.mManager = sliceManager;
                    VarHandle.storeStoreFence();
                    this.mPinnedSliceUris = new ArrayList(sliceManagerWrapper.getPinnedSlices());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.mPinnedSliceUris;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return "vnd.android.slice";
    }

    @Override // androidx.core.app.CoreComponentFactory.CompatWrapped
    public Object getWrapper() {
        final String[] strArr = this.mAutoGrantPermissions;
        return new android.app.slice.SliceProvider(this, strArr) { // from class: androidx.slice.compat.SliceProviderWrapperContainer$SliceProviderWrapper
            private static final String EXTRA_INTENT = "slice_intent";
            private static final String EXTRA_URI = "slice_uri";
            private static final String METHOD_BIND = "bind_slice";
            private static final String METHOD_MAP = "map_slice";
            private static final String TAG = "SliceProviderWrapper";
            private String[] mAutoGrantPermissions;
            private SliceManager mSliceManager;
            private SliceProvider mSliceProvider;

            {
                super(strArr);
                this.mAutoGrantPermissions = (strArr == null || strArr.length == 0) ? null : strArr;
                this.mSliceProvider = this;
            }

            private void checkPermissions(Uri uri) {
                if (uri != null) {
                    for (String str : this.mAutoGrantPermissions) {
                        if (getContext().checkCallingPermission(str) == 0) {
                            this.mSliceManager.grantSlicePermission(str, uri);
                            getContext().getContentResolver().notifyChange(uri, null);
                            return;
                        }
                    }
                }
            }

            @Override // android.app.slice.SliceProvider, android.content.ContentProvider
            public void attachInfo(Context context, ProviderInfo providerInfo) {
                this.mSliceProvider.attachInfo(context, providerInfo);
                super.attachInfo(context, providerInfo);
                this.mSliceManager = (SliceManager) context.getSystemService(SliceManager.class);
            }

            @Override // android.app.slice.SliceProvider, android.content.ContentProvider
            public Bundle call(String str, String str2, Bundle bundle) {
                Intent intent;
                if (this.mAutoGrantPermissions != null) {
                    Uri uriOnMapIntentToUri = null;
                    if (METHOD_BIND.equals(str)) {
                        if (bundle != null) {
                            uriOnMapIntentToUri = (Uri) bundle.getParcelable(EXTRA_URI);
                        }
                    } else if (METHOD_MAP.equals(str) && (intent = (Intent) bundle.getParcelable(EXTRA_INTENT)) != null) {
                        uriOnMapIntentToUri = onMapIntentToUri(intent);
                    }
                    if (uriOnMapIntentToUri != null && this.mSliceManager.checkSlicePermission(uriOnMapIntentToUri, Binder.getCallingPid(), Binder.getCallingUid()) != 0) {
                        checkPermissions(uriOnMapIntentToUri);
                    }
                }
                return "androidx.remotecallback.method.PROVIDER_CALLBACK".equals(str) ? this.mSliceProvider.call(str, str2, bundle) : super.call(str, str2, bundle);
            }

            @Override // android.app.slice.SliceProvider
            public android.app.slice.Slice onBindSlice(Uri uri, Set<SliceSpec> set) {
                ArraySet arraySet = new ArraySet(0);
                if (set != null) {
                    Iterator<SliceSpec> it = set.iterator();
                    while (it.hasNext()) {
                        SliceSpec next = it.next();
                        arraySet.add(next == null ? null : new androidx.slice.SliceSpec(next.getType(), next.getRevision()));
                    }
                }
                SliceProvider.setSpecs(arraySet);
                try {
                    return SliceConvert.unwrap(this.mSliceProvider.onBindSlice(uri));
                } catch (Exception e) {
                    Log.wtf(TAG, "Slice with URI " + uri.toString() + " is invalid.", e);
                    return null;
                } finally {
                    SliceProvider.setSpecs(null);
                }
            }

            @Override // android.content.ContentProvider
            public boolean onCreate() {
                return true;
            }

            @Override // android.app.slice.SliceProvider
            public PendingIntent onCreatePermissionRequest(Uri uri) {
                if (this.mAutoGrantPermissions != null) {
                    checkPermissions(uri);
                }
                PendingIntent pendingIntentOnCreatePermissionRequest = this.mSliceProvider.onCreatePermissionRequest(uri, getCallingPackage());
                return pendingIntentOnCreatePermissionRequest != null ? pendingIntentOnCreatePermissionRequest : super.onCreatePermissionRequest(uri);
            }

            @Override // android.app.slice.SliceProvider
            public Collection<Uri> onGetSliceDescendants(Uri uri) {
                return this.mSliceProvider.onGetSliceDescendants(uri);
            }

            @Override // android.app.slice.SliceProvider
            public Uri onMapIntentToUri(Intent intent) {
                return this.mSliceProvider.onMapIntentToUri(intent);
            }

            @Override // android.app.slice.SliceProvider
            public void onSlicePinned(Uri uri) {
                this.mSliceProvider.onSlicePinned(uri);
                this.mSliceProvider.handleSlicePinned(uri);
            }

            @Override // android.app.slice.SliceProvider
            public void onSliceUnpinned(Uri uri) {
                this.mSliceProvider.onSliceUnpinned(uri);
                this.mSliceProvider.handleSliceUnpinned(uri);
            }
        };
    }

    public void handleSlicePinned(Uri uri) {
        List<Uri> pinnedSlices = getPinnedSlices();
        if (pinnedSlices.contains(uri)) {
            return;
        }
        pinnedSlices.add(uri);
    }

    public void handleSliceUnpinned(Uri uri) {
        List<Uri> pinnedSlices = getPinnedSlices();
        if (pinnedSlices.contains(uri)) {
            pinnedSlices.remove(uri);
        }
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    public abstract Slice onBindSlice(Uri uri);

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return onCreateSliceProvider();
    }

    public CompatPermissionManager onCreatePermissionManager(String[] strArr) {
        Context context = getContext();
        String strConcat = "slice_perms_".concat(getClass().getName());
        Process.myUid();
        CompatPermissionManager compatPermissionManager = new CompatPermissionManager();
        compatPermissionManager.mContext = context;
        compatPermissionManager.mPrefsName = strConcat;
        VarHandle.storeStoreFence();
        return compatPermissionManager;
    }

    public PendingIntent onCreatePermissionRequest(Uri uri, String str) {
        return null;
    }

    public abstract boolean onCreateSliceProvider();

    public Collection<Uri> onGetSliceDescendants(Uri uri) {
        return Collections.EMPTY_LIST;
    }

    public Uri onMapIntentToUri(Intent intent) {
        throw new UnsupportedOperationException("This provider has not implemented intent to uri mapping");
    }

    public void onSlicePinned(Uri uri) {
    }

    public void onSliceUnpinned(Uri uri) {
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public void validateIncomingAuthority(String str) {
        String string;
        if (matchesOurAuthorities(getAuthorityWithoutUserId(str))) {
            return;
        }
        String strM = Bundler$$ExternalSyntheticOutline0.m("The authority ", str, " does not match the one of the contentProvider: ");
        if (this.mAuthority != null) {
            StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(strM);
            sbM.append(this.mAuthority);
            string = sbM.toString();
        } else {
            StringBuilder sbM2 = ChangeList$$ExternalSyntheticOutline0.m(strM);
            sbM2.append(Arrays.toString(this.mAuthorities));
            string = sbM2.toString();
        }
        throw new SecurityException(string);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
        return null;
    }

    public SliceProvider(String... strArr) {
        this.mContext = null;
        this.mCompatLock = new Object();
        this.mPinnedSliceUrisLock = new Object();
        this.mAutoGrantPermissions = strArr;
    }
}
