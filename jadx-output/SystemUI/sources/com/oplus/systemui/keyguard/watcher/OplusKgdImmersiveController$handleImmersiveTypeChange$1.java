package com.oplus.systemui.keyguard.watcher;

import android.graphics.Bitmap;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdImmersiveController$handleImmersiveTypeChange$1 implements Runnable {
    public /* synthetic */ int $loadGeneration;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKgdImmersiveController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController$handleImmersiveTypeChange$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $loadGeneration;
        public /* synthetic */ Bitmap $loaded;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusKgdImmersiveController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    int i = this.$loadGeneration;
                    int i2 = this.this$0.typeChangeLoadGeneration;
                    OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
                    if (i == i2) {
                        Integer num = oplusKgdImmersiveController.currentImmersiveType;
                        if ((num == null || num.intValue() != -1) && (num == null || num.intValue() != 1)) {
                            OplusKgdImmersiveController oplusKgdImmersiveController2 = this.this$0;
                            Bitmap bitmap = this.$loaded;
                            oplusKgdImmersiveController2.getClass();
                            OplusKgdImmersiveController.recycleBitmap$1(bitmap);
                            KgdLogUtil.w("OplusKgdImmersiveController", "ignore type change enter, type=" + num);
                            break;
                        } else {
                            this.this$0.updateImmersiveLockScreenWallpaper(this.$loaded, 3, num);
                            break;
                        }
                    } else {
                        Bitmap bitmap2 = this.$loaded;
                        oplusKgdImmersiveController.getClass();
                        OplusKgdImmersiveController.recycleBitmap$1(bitmap2);
                        break;
                    }
                    break;
                case 1:
                    OplusKgdImmersiveController oplusKgdImmersiveController3 = this.this$0;
                    oplusKgdImmersiveController3.desktopWallpaperLoading = false;
                    int i3 = this.$loadGeneration;
                    int i4 = oplusKgdImmersiveController3.desktopWallpaperLoadToken;
                    Bitmap bitmap3 = this.$loaded;
                    if (i3 == i4) {
                        if (bitmap3 != null && !bitmap3.isRecycled()) {
                            Bitmap bitmap4 = this.this$0.desktopWallpaperBitmap;
                            this.this$0.desktopWallpaperBitmap = this.$loaded;
                            if (bitmap4 != null && bitmap4 != this.$loaded && !bitmap4.isRecycled()) {
                                bitmap4.recycle();
                            }
                            KgdLogUtil.i("OplusKgdImmersiveController", "prefetchDesktopWallpaperBitmap ready");
                            break;
                        } else {
                            KgdLogUtil.w("OplusKgdImmersiveController", "prefetchDesktopWallpaperBitmap fail");
                            break;
                        }
                    } else if (bitmap3 != null) {
                        if (bitmap3.isRecycled()) {
                            bitmap3 = null;
                        }
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                            break;
                        }
                    }
                    break;
                default:
                    OplusKgdImmersiveController.access$onAppSleepScreenshotFinished(this.this$0, this.$loadGeneration, this.$loaded);
                    break;
            }
        }
    }

    public /* synthetic */ OplusKgdImmersiveController$handleImmersiveTypeChange$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        switch (this.$r8$classId) {
            case 0:
                Integer num2 = this.this$0.currentImmersiveType;
                if ((num2 != null && num2.intValue() == -1) || ((num = this.this$0.currentImmersiveType) != null && num.intValue() == 1)) {
                    Bitmap bitmapAccess$loadCurrentWallpaperBlurBitmap = OplusKgdImmersiveController.access$loadCurrentWallpaperBlurBitmap(this.this$0);
                    OplusKgdImmersiveController$handler$1 oplusKgdImmersiveController$handler$1 = this.this$0.handler;
                    int i = this.$loadGeneration;
                    OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.$loadGeneration = i;
                    anonymousClass1.this$0 = oplusKgdImmersiveController;
                    anonymousClass1.$loaded = bitmapAccess$loadCurrentWallpaperBlurBitmap;
                    VarHandle.storeStoreFence();
                    oplusKgdImmersiveController$handler$1.post(anonymousClass1);
                    break;
                }
                break;
            default:
                OplusKgdImmersiveController.access$onAppSleepScreenshotFinished(this.this$0, this.$loadGeneration, null);
                break;
        }
    }
}
