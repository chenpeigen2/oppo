package androidx.slice;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Pair;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.slice.SliceViewManagerBase$SliceListenerImpl;
import androidx.slice.widget.SliceLiveData;
import androidx.slice.widget.SliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliceViewManagerWrapper {
    public ArrayMap mCachedAuthorities;
    public ArrayMap mCachedSuspendFlags;
    public Context mContext;
    public android.util.ArrayMap mListenerLookup;
    public android.app.slice.SliceManager mManager;
    public ArraySet mSpecs;

    public static SliceViewManagerWrapper getInstance(Context context) {
        android.app.slice.SliceManager sliceManager = (android.app.slice.SliceManager) context.getSystemService(android.app.slice.SliceManager.class);
        SliceViewManagerWrapper sliceViewManagerWrapper = new SliceViewManagerWrapper();
        sliceViewManagerWrapper.mListenerLookup = new android.util.ArrayMap();
        sliceViewManagerWrapper.mContext = context;
        sliceViewManagerWrapper.mCachedSuspendFlags = new ArrayMap(0);
        sliceViewManagerWrapper.mCachedAuthorities = new ArrayMap(0);
        sliceViewManagerWrapper.mManager = sliceManager;
        ArraySet<SliceSpec> arraySet = SliceLiveData.SUPPORTED_SPECS;
        ArraySet arraySet2 = new ArraySet(0);
        if (arraySet != null) {
            for (SliceSpec sliceSpec : arraySet) {
                arraySet2.add(sliceSpec == null ? null : new android.app.slice.SliceSpec(sliceSpec.getType(), sliceSpec.getRevision()));
            }
        }
        sliceViewManagerWrapper.mSpecs = arraySet2;
        VarHandle.storeStoreFence();
        return sliceViewManagerWrapper;
    }

    public final boolean isAuthoritySuspended(String str) {
        ArrayMap arrayMap = this.mCachedAuthorities;
        String str2 = (String) arrayMap.get(str);
        if (str2 == null) {
            ProviderInfo providerInfoResolveContentProvider = this.mContext.getPackageManager().resolveContentProvider(str, 0);
            if (providerInfoResolveContentProvider == null) {
                return false;
            }
            str2 = providerInfoResolveContentProvider.packageName;
            arrayMap.put(str, str2);
        }
        ArrayMap arrayMap2 = this.mCachedSuspendFlags;
        Boolean boolValueOf = (Boolean) arrayMap2.get(str2);
        if (boolValueOf == null) {
            try {
                boolValueOf = Boolean.valueOf((this.mContext.getPackageManager().getApplicationInfo(str2, 0).flags & 1073741824) != 0);
                arrayMap2.put(str2, boolValueOf);
            } catch (PackageManager.NameNotFoundException unused) {
                return false;
            }
        }
        return boolValueOf.booleanValue();
    }

    public final void pinSlice(Uri uri) {
        try {
            this.mManager.pinSlice(uri, this.mSpecs);
        } catch (RuntimeException e) {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.mContext.getContentResolver().acquireContentProviderClient(uri);
            if (contentProviderClientAcquireContentProviderClient == null) {
                Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m(uri, "No provider found for "));
            } else {
                contentProviderClientAcquireContentProviderClient.release();
                throw e;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.ContentObserver, androidx.slice.SliceViewManagerBase$SliceListenerImpl$2] */
    public final void registerSliceCallback(Uri uri, SliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0 sliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0) {
        Handler handler = new Handler(Looper.getMainLooper());
        SliceViewManagerBase$1 sliceViewManagerBase$1 = new SliceViewManagerBase$1();
        sliceViewManagerBase$1.val$h = handler;
        VarHandle.storeStoreFence();
        final SliceViewManagerBase$SliceListenerImpl sliceViewManagerBase$SliceListenerImpl = new SliceViewManagerBase$SliceListenerImpl();
        sliceViewManagerBase$SliceListenerImpl.this$0 = this;
        SliceViewManagerBase$SliceListenerImpl.AnonymousClass1 anonymousClass1 = new SliceViewManagerBase$SliceListenerImpl.AnonymousClass1();
        anonymousClass1.this$1 = sliceViewManagerBase$SliceListenerImpl;
        VarHandle.storeStoreFence();
        sliceViewManagerBase$SliceListenerImpl.mUpdateSlice = anonymousClass1;
        ?? r2 = new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: androidx.slice.SliceViewManagerBase$SliceListenerImpl.2
            public AnonymousClass2(Handler handler2) {
                super(handler2);
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                AsyncTask.execute(SliceViewManagerBase$SliceListenerImpl.this.mUpdateSlice);
            }
        };
        sliceViewManagerBase$SliceListenerImpl.mObserver = r2;
        sliceViewManagerBase$SliceListenerImpl.mUri = uri;
        sliceViewManagerBase$SliceListenerImpl.mExecutor = sliceViewManagerBase$1;
        sliceViewManagerBase$SliceListenerImpl.mCallback = sliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        Pair pair = new Pair(uri, sliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0);
        synchronized (this.mListenerLookup) {
            try {
                SliceViewManagerBase$SliceListenerImpl sliceViewManagerBase$SliceListenerImpl2 = (SliceViewManagerBase$SliceListenerImpl) this.mListenerLookup.put(pair, sliceViewManagerBase$SliceListenerImpl);
                if (sliceViewManagerBase$SliceListenerImpl2 != null) {
                    sliceViewManagerBase$SliceListenerImpl2.stopListening();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ContentProviderClient contentProviderClientAcquireContentProviderClient = this.mContext.getContentResolver().acquireContentProviderClient(uri);
        if (contentProviderClientAcquireContentProviderClient != null) {
            contentProviderClientAcquireContentProviderClient.release();
            this.mContext.getContentResolver().registerContentObserver(uri, true, r2);
            if (sliceViewManagerBase$SliceListenerImpl.mPinned) {
                return;
            }
            try {
                pinSlice(uri);
                sliceViewManagerBase$SliceListenerImpl.mPinned = true;
            } catch (SecurityException unused) {
            }
        }
    }
}
