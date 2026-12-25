package com.oplus.systemui.keyguard.clockstyle;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0;
import com.oplus.keyguard.CommonConstants;
import com.oplus.posteffect.BlurBitmapFactory;
import com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperDeliveryController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardWallpaperDeliveryController$handleTargetBitmap$1 implements Runnable {
    public /* synthetic */ boolean $forceSend;
    public /* synthetic */ boolean $isLiveWallpaper;
    public /* synthetic */ String $reason;
    public /* synthetic */ BlurBitmapFactory $sourceFactory;
    public /* synthetic */ Bitmap $targetBitmap;
    public /* synthetic */ KeyguardWallpaperDeliveryController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperDeliveryController$handleTargetBitmap$1$4, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ Bundle $baseColorInfo;
        public /* synthetic */ boolean $isClockPickColorMode;
        public /* synthetic */ AtomicBoolean $isComputeCancelled;
        public /* synthetic */ boolean $isLiveWallpaper;
        public /* synthetic */ boolean $isMaterialPickColorModeEnabled;
        public /* synthetic */ Rect $materialRect;
        public /* synthetic */ BlurBitmapFactory $sourceFactory;
        public /* synthetic */ Bitmap $targetBitmap;
        public /* synthetic */ KeyguardWallpaperDeliveryController this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperDeliveryController$handleTargetBitmap$1$4$2, reason: invalid class name */
        public final class AnonymousClass2 implements Runnable {
            public /* synthetic */ Bundle $colorInfo;
            public /* synthetic */ boolean $isLiveWallpaper;
            public /* synthetic */ BlurBitmapFactory $sourceFactory;
            public /* synthetic */ Bitmap $targetBitmap;
            public /* synthetic */ KeyguardWallpaperDeliveryController this$0;

            @Override // java.lang.Runnable
            public final void run() {
                KeyguardWallpaperDeliveryController.access$deliverWallpaperBitmapToClock(this.this$0, this.$targetBitmap, this.$colorInfo, this.$isLiveWallpaper, this.$sourceFactory);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$targetBitmap.isRecycled()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardWallpaperDeliveryController-->buildWallpaperOptions: bitmap is recycled, skip");
                    return;
                }
                return;
            }
            KeyguardWallpaperDeliveryController keyguardWallpaperDeliveryController = this.this$0;
            Context context = keyguardWallpaperDeliveryController.context;
            Bitmap bitmap = this.$targetBitmap;
            Rect rect = this.$materialRect;
            Bundle bundle = this.$baseColorInfo;
            boolean z = this.$isClockPickColorMode;
            boolean z2 = this.$isMaterialPickColorModeEnabled;
            AtomicBoolean atomicBoolean = this.$isComputeCancelled;
            KeyguardWallpaperDeliveryController.ColorEntry colorEntryComputeColorEntry = z ? KeyguardWallpaperDeliveryController.computeColorEntry(context, bitmap, null, atomicBoolean) : null;
            KeyguardWallpaperDeliveryController.ColorEntry colorEntryComputeColorEntry2 = z2 ? KeyguardWallpaperDeliveryController.computeColorEntry(context, bitmap, rect, atomicBoolean) : null;
            if (colorEntryComputeColorEntry != null) {
                bundle = MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0.m("withBlurOption", false);
                bundle.putInt("darkWallpaperColor", colorEntryComputeColorEntry.getDarkColor());
                bundle.putInt("lightWallpaperColor", colorEntryComputeColorEntry.getLightColor());
                bundle.putInt("wallpaperColor", colorEntryComputeColorEntry.getColor());
                bundle.putBoolean("isWallpaperDark", colorEntryComputeColorEntry.isWallpaperDark);
                bundle.putInt("colorSeed", colorEntryComputeColorEntry.getColorSeed());
                bundle.putBoolean("isLiveWallpaperObserverRegistered", keyguardWallpaperDeliveryController.isLiveWallpaperObserverRegistered);
            } else if (bundle == null) {
                bundle = new Bundle();
            }
            if (colorEntryComputeColorEntry2 != null) {
                bundle.putInt(CommonConstants.MATERIAL_RES_COLORING_TYPE, 4);
                bundle.putInt(CommonConstants.MATERIAL_RES_TINTCOLOR, colorEntryComputeColorEntry2.getColor());
            }
            Handler handler = this.this$0.mainHandler;
            KeyguardWallpaperDeliveryController keyguardWallpaperDeliveryController2 = this.this$0;
            Bitmap bitmap2 = this.$targetBitmap;
            boolean z3 = this.$isLiveWallpaper;
            BlurBitmapFactory blurBitmapFactory = this.$sourceFactory;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = keyguardWallpaperDeliveryController2;
            anonymousClass2.$targetBitmap = bitmap2;
            anonymousClass2.$colorInfo = bundle;
            anonymousClass2.$isLiveWallpaper = z3;
            anonymousClass2.$sourceFactory = blurBitmapFactory;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x011a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperDeliveryController$handleTargetBitmap$1.run():void");
    }
}
