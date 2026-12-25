package androidx.media3.session;

import android.content.ComponentName;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.Util;
import androidx.media3.session.legacy.IMediaSession;
import androidx.media3.session.legacy.LegacyParcelableUtil;
import androidx.media3.session.legacy.MediaSessionCompat;
import androidx.versionedparcelable.ParcelUtils;
import androidx.versionedparcelable.VersionedParcelable;
import com.google.common.base.Preconditions;
import java.util.HashSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SessionToken {
    public static final String FIELD_IMPL;
    public static final String FIELD_IMPL_TYPE;
    public SessionTokenImpl impl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SessionTokenImpl {
        Object getBinder();

        ComponentName getComponentName();

        Bundle getExtras();

        int getInterfaceVersion();

        int getLibraryVersion();

        String getPackageName();

        MediaSession.Token getPlatformToken();

        String getServiceName();

        int getType();

        int getUid();

        boolean isLegacySession();
    }

    static {
        HashSet hashSet = MediaLibraryInfo.registeredModules;
        synchronized (MediaLibraryInfo.class) {
            if (MediaLibraryInfo.registeredModules.add("media3.session")) {
                MediaLibraryInfo.registeredModulesString += ", media3.session";
            }
        }
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_IMPL_TYPE = Integer.toString(0, 36);
        FIELD_IMPL = Integer.toString(1, 36);
    }

    public static SessionToken access$000(Bundle bundle, MediaSession.Token token) {
        SessionToken sessionToken = new SessionToken();
        String str = FIELD_IMPL_TYPE;
        Preconditions.checkArgument(bundle.containsKey(str), "Impl type needs to be set.");
        int i = bundle.getInt(str);
        Bundle bundle2 = bundle.getBundle(FIELD_IMPL);
        bundle2.getClass();
        if (i == 0) {
            String str2 = SessionTokenImplBase.FIELD_UID;
            Preconditions.checkArgument(bundle2.containsKey(str2), "uid should be set.");
            int i2 = bundle2.getInt(str2);
            String str3 = SessionTokenImplBase.FIELD_TYPE;
            Preconditions.checkArgument(bundle2.containsKey(str3), "type should be set.");
            int i3 = bundle2.getInt(str3);
            int i4 = bundle2.getInt(SessionTokenImplBase.FIELD_LIBRARY_VERSION, 1000000);
            int i5 = bundle2.getInt(SessionTokenImplBase.FIELD_INTERFACE_VERSION, 0);
            String string = bundle2.getString(SessionTokenImplBase.FIELD_PACKAGE_NAME);
            Preconditions.checkArgument(!TextUtils.isEmpty(string), "package name should be set.");
            String string2 = bundle2.getString(SessionTokenImplBase.FIELD_SERVICE_NAME, "");
            IBinder binder = bundle2.getBinder(SessionTokenImplBase.FIELD_ISESSION);
            ComponentName componentName = (ComponentName) bundle2.getParcelable(SessionTokenImplBase.FIELD_COMPONENT_NAME);
            Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(bundle2.getBundle(SessionTokenImplBase.FIELD_EXTRAS));
            MediaSession.Token token2 = (MediaSession.Token) bundle2.getParcelable(SessionTokenImplBase.FIELD_PLATFORM_TOKEN);
            MediaSession.Token token3 = token2 != null ? token2 : token;
            if (bundleConvertToNullIfInvalid == null) {
                bundleConvertToNullIfInvalid = Bundle.EMPTY;
            }
            sessionToken.impl = new SessionTokenImplBase(i2, i3, i4, i5, string, string2, componentName, binder, bundleConvertToNullIfInvalid, token3);
            return sessionToken;
        }
        Bundle bundle3 = bundle2.getBundle(SessionTokenImplLegacy.FIELD_LEGACY_TOKEN);
        MediaSessionCompat.Token token4 = null;
        if (bundle3 != null) {
            Parcelable.Creator<MediaSessionCompat.Token> creator = MediaSessionCompat.Token.CREATOR;
            ClassLoader classLoader = MediaSessionCompat.class.getClassLoader();
            classLoader.getClass();
            bundle3.setClassLoader(classLoader);
            androidx.media3.session.legacy.IMediaSession iMediaSessionAsInterface = IMediaSession.Stub.asInterface(bundle3.getBinder("android.support.v4.media.session.EXTRA_BINDER"));
            VersionedParcelable versionedParcelable = ParcelUtils.getVersionedParcelable(bundle3);
            MediaSessionCompat.Token token5 = (MediaSessionCompat.Token) LegacyParcelableUtil.convert(bundle3.getParcelable("android.support.v4.media.session.TOKEN"), MediaSessionCompat.Token.CREATOR);
            if (token5 != null) {
                token4 = new MediaSessionCompat.Token(token5.inner, iMediaSessionAsInterface, versionedParcelable);
            }
        }
        MediaSessionCompat.Token token6 = token4;
        String str4 = SessionTokenImplLegacy.FIELD_UID;
        Preconditions.checkArgument(bundle2.containsKey(str4), "uid should be set.");
        int i6 = bundle2.getInt(str4);
        String str5 = SessionTokenImplLegacy.FIELD_TYPE;
        Preconditions.checkArgument(bundle2.containsKey(str5), "type should be set.");
        int i7 = bundle2.getInt(str5);
        ComponentName componentName2 = (ComponentName) bundle2.getParcelable(SessionTokenImplLegacy.FIELD_COMPONENT_NAME);
        String string3 = bundle2.getString(SessionTokenImplLegacy.FIELD_PACKAGE_NAME);
        Preconditions.checkArgument(!TextUtils.isEmpty(string3), "package name should be set.");
        Bundle bundleConvertToNullIfInvalid2 = Util.convertToNullIfInvalid(bundle2.getBundle(SessionTokenImplLegacy.FIELD_EXTRAS));
        if (bundleConvertToNullIfInvalid2 == null) {
            bundleConvertToNullIfInvalid2 = Bundle.EMPTY;
        }
        sessionToken.impl = new SessionTokenImplLegacy(token6, i6, i7, componentName2, string3, bundleConvertToNullIfInvalid2);
        return sessionToken;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SessionToken) {
            return this.impl.equals(((SessionToken) obj).impl);
        }
        return false;
    }

    public Object getBinder() {
        return this.impl.getBinder();
    }

    public ComponentName getComponentName() {
        return this.impl.getComponentName();
    }

    public Bundle getExtras() {
        return this.impl.getExtras();
    }

    public int getInterfaceVersion() {
        return this.impl.getInterfaceVersion();
    }

    public String getPackageName() {
        return this.impl.getPackageName();
    }

    public MediaSession.Token getPlatformToken() {
        return this.impl.getPlatformToken();
    }

    public String getServiceName() {
        return this.impl.getServiceName();
    }

    public int getSessionVersion() {
        return this.impl.getLibraryVersion();
    }

    public int getType() {
        return this.impl.getType();
    }

    public int getUid() {
        return this.impl.getUid();
    }

    public final int hashCode() {
        return this.impl.hashCode();
    }

    public final String toString() {
        return this.impl.toString();
    }
}
