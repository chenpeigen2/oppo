package com.oplus.providers;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.net.Uri;
import android.provider.BaseColumns;
import android.provider.Settings;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.providers.utils.OplusVersionUtils;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AppSettings implements BaseColumns {
    public static final String AUTHORITY = (String) getAuthority();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class NameValueTable implements BaseColumns {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Nonpersist extends NameValueTable {
        public static final Uri CONTENT_URI;
        public static final NameValueCache sNameValueCache;

        static {
            Uri uri = Uri.parse("content://" + AppSettings.AUTHORITY + "/nonpersist");
            CONTENT_URI = uri;
            sNameValueCache = new NameValueCache(uri, "GET_nonpersist", new NameValueCache(uri));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Secure extends NameValueTable {
        public static final Uri CONTENT_URI;
        public static final NameValueCache sNameValueCache;

        static {
            Uri uri = Uri.parse("content://" + AppSettings.AUTHORITY + "/secure");
            CONTENT_URI = uri;
            sNameValueCache = new NameValueCache(uri, "GET_secure", new NameValueCache(uri));
        }

        public static int getInt(ContentResolver contentResolver, String str, int i) {
            String stringForUser = sNameValueCache.getStringForUser(contentResolver, str, -100);
            if (stringForUser != null) {
                try {
                    return Integer.parseInt(stringForUser);
                } catch (NumberFormatException e) {
                    Log.e("AppSettings", "Secure getInt has Exception: " + e.getMessage());
                }
            }
            return i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract class System extends NameValueTable {
        public static final NameValueCache sNameValueCache;

        static {
            Uri uri = Uri.parse("content://" + AppSettings.AUTHORITY + "/system");
            sNameValueCache = new NameValueCache(uri, "GET_system", new NameValueCache(uri));
        }
    }

    static {
        Settings.System.getUriFor("video_call");
        Settings.System.getUriFor("sip_call");
        Settings.System.getUriFor("mms_notification");
        Settings.System.getUriFor("ringtone_sim2");
        Settings.System.getUriFor("notification_sim2");
        Settings.System.getUriFor("calendar_sound");
    }

    private static Object getAuthority() {
        if (OplusVersionUtils.IS_OS_VERSION_11_3) {
            return "com.oplus.appplatform.settings";
        }
        return null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NameValueCache {
        public static final String[] SELECT_VALUE_PROJECTION = {"value"};
        public final Object mCallGetCommand;
        public final Object mProviderHolder;
        public final Uri mUri;

        public NameValueCache(Uri uri) {
            this.mProviderHolder = new Object();
            this.mUri = uri;
            this.mCallGetCommand = new ConcurrentHashMap();
        }

        public ContentProviderClient getProviderForUser(ContentResolver contentResolver, int i) {
            if (i != -100 && i < 0) {
                Log.e("AppSettings", "Cannot support user id (below zero) : " + i + " . Please use @link [ActivityManager.getCurrentUser] instead.");
                return null;
            }
            synchronized (this.mProviderHolder) {
                try {
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = (ContentProviderClient) ((ConcurrentHashMap) this.mCallGetCommand).get(Integer.valueOf(i));
                    if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                        contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(getUriWithUserId(i).getAuthority());
                        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                            Log.e("AppSettings", "getProviderForUser contentProvider == null,uid:" + i + " ,uri: " + getUriWithUserId(i).getAuthority());
                            return null;
                        }
                        ((ConcurrentHashMap) this.mCallGetCommand).put(Integer.valueOf(i), contentProviderClientAcquireUnstableContentProviderClient);
                    }
                    return contentProviderClientAcquireUnstableContentProviderClient;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:49:0x00fb A[PHI: r7
  0x00fb: PHI (r7v2 android.content.ContentProviderClient) = (r7v1 android.content.ContentProviderClient), (r7v3 android.content.ContentProviderClient) binds: [B:80:0x0188, B:48:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 6 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String getStringForUser(android.content.ContentResolver r23, java.lang.String r24, int r25) {
            /*
                Method dump skipped, instructions count: 403
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.providers.AppSettings.NameValueCache.getStringForUser(android.content.ContentResolver, java.lang.String, int):java.lang.String");
        }

        public Uri getUriWithUserId(int i) {
            Uri uri = this.mUri;
            if (i == -100) {
                return uri;
            }
            Uri.Builder builderBuildUpon = uri.buildUpon();
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "", "@");
            sbM.append(this.mUri.getEncodedAuthority());
            builderBuildUpon.encodedAuthority(sbM.toString());
            return builderBuildUpon.build();
        }

        public ContentProviderClient reacquireProviderForUser(ContentResolver contentResolver, int i) {
            synchronized (this.mProviderHolder) {
                try {
                    if (((ConcurrentHashMap) this.mCallGetCommand).containsKey(Integer.valueOf(i))) {
                        ((ConcurrentHashMap) this.mCallGetCommand).remove(Integer.valueOf(i));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return getProviderForUser(contentResolver, i);
        }

        public NameValueCache(Uri uri, String str, NameValueCache nameValueCache) {
            this.mUri = uri;
            this.mCallGetCommand = str;
            this.mProviderHolder = nameValueCache;
        }
    }
}
