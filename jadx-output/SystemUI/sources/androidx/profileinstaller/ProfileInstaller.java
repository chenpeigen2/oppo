package androidx.profileinstaller;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ProfileInstaller {
    public static final String PROFILE_BASE_DIR = "/data/misc/profiles/cur/" + UserInfo.getCurrentUserId();
    public static final AnonymousClass1 EMPTY_DIAGNOSTICS = new AnonymousClass1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.profileinstaller.ProfileInstaller$1, reason: invalid class name */
    public final class AnonymousClass1 {
        public final void onResultReceived(int i, Object obj) {
        }
    }
}
