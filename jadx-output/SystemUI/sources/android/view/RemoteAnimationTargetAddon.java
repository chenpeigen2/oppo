package android.view;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RemoteAnimationTargetAddon {
    public static final RemoteAnimationTargetAddon INSTANCE = new RemoteAnimationTargetAddon();

    public final RemoteAnimationTargetExtImpl getExt(RemoteAnimationTarget remoteAnimationTarget) {
        RemoteAnimationTargetExtImpl remoteAnimationTargetExtImpl = remoteAnimationTarget.mExt;
        if (remoteAnimationTargetExtImpl instanceof RemoteAnimationTargetExtImpl) {
            return remoteAnimationTargetExtImpl;
        }
        return null;
    }
}
