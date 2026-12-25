package com.oplus.systemui.keyguard.watcher;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKgdImmersiveController$immersiveAlphaAnimation$2$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKgdImmersiveController this$0;

    public /* synthetic */ OplusKgdImmersiveController$immersiveAlphaAnimation$2$1$2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    MobileInputLogger$$ExternalSyntheticOutline0.m(oplusKgdImmersiveController.isImmersiveWallpaperState, "OplusKgdImmersiveController-->", "SystemUi--Keyguard", NotificationPanelViewController$$ExternalSyntheticOutline0.m("onAnimationEnd: isCanceled=", z, ",currValue=", f, ", isImmersiveWallpaperState="));
                }
                if (!z) {
                    if (f != 1.0f || this.this$0.isImmersiveWallpaperState != 3) {
                        if (f == 0.0f) {
                            if (this.this$0.isImmersiveWallpaperState < 2) {
                                OplusKgdImmersiveController oplusKgdImmersiveController2 = this.this$0;
                                if (!oplusKgdImmersiveController2.pendingMusicScreenOffEnter && !oplusKgdImmersiveController2.pendingMusicSurfaceAttach && !oplusKgdImmersiveController2.pendingBitmapSurfaceAttach) {
                                    oplusKgdImmersiveController2.isLockImmersive = false;
                                    OplusKgdImmersiveController.ImmersiveRenderMode immersiveRenderMode = oplusKgdImmersiveController2.immersiveRenderMode;
                                    OplusKgdImmersiveController.ImmersiveRenderMode immersiveRenderMode2 = OplusKgdImmersiveController.ImmersiveRenderMode.MUSIC_VIEW;
                                    OplusKgdImmersiveController oplusKgdImmersiveController3 = this.this$0;
                                    if (immersiveRenderMode != immersiveRenderMode2) {
                                        oplusKgdImmersiveController3.releaseMusicPipelineSilently();
                                        this.this$0.safeReleaseActiveImmersiveSurface();
                                        break;
                                    } else if (!oplusKgdImmersiveController3.musicExitShouldClearState) {
                                        oplusKgdImmersiveController3.getMusicArtHostContainer().setVisibility(8);
                                        this.this$0.releaseMusicSurface();
                                        if (this.this$0.isImmersiveWallpaperState == 1) {
                                            this.this$0.setImmersiveWallpaperState(0);
                                            break;
                                        }
                                    } else {
                                        oplusKgdImmersiveController3.isImmersiveWallpaper = false;
                                        this.this$0.setImmersiveWallpaperState(0);
                                        OplusKgdImmersiveController oplusKgdImmersiveController4 = this.this$0;
                                        oplusKgdImmersiveController4.musicExitShouldClearState = false;
                                        oplusKgdImmersiveController4.releaseMusicSurface();
                                        this.this$0.clearMusicImmersiveState();
                                        if (this.this$0.surfaceControlViewHost != null) {
                                            this.this$0.releaseMaskViewSurface();
                                            this.this$0.clearCropBitmap(true);
                                            break;
                                        }
                                    }
                                }
                            }
                            OplusLockIconView$$ExternalSyntheticOutline0.m(this.this$0.isImmersiveWallpaperState, "ignore outdated fade-out end, state=", "OplusKgdImmersiveController");
                            break;
                        }
                    } else {
                        OplusKgdImmersiveController oplusKgdImmersiveController5 = this.this$0;
                        oplusKgdImmersiveController5.replaceAOD(oplusKgdImmersiveController5.lastUiState);
                        this.this$0.onMusicLockEnterAnimationFinished();
                        break;
                    }
                }
                break;
            default:
                if (!z) {
                    OplusKgdImmersiveController oplusKgdImmersiveController6 = this.this$0;
                    if (oplusKgdImmersiveController6.isPipelineCrossfading && f >= 1.0f) {
                        OplusKgdImmersiveController.access$finishPipelineCrossfade(oplusKgdImmersiveController6);
                        break;
                    }
                }
                break;
        }
    }
}
