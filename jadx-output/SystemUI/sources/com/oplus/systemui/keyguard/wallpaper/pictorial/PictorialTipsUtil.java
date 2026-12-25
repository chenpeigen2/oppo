package com.oplus.systemui.keyguard.wallpaper.pictorial;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.DependencyEx;
import com.android.systemui.plugins.ActivityStarter;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.RmPictorialFactory;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialFactory;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PictorialTipsUtil {
    public static final PictorialTipsUtil INSTANCE = new PictorialTipsUtil();
    private static final String TAG = "PictorialTipsUtil";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialTipsUtil$clickDetail$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Bundle $bundle;
        public /* synthetic */ Intent $clickDetailIntent;
        public /* synthetic */ Context $context;
        public /* synthetic */ PictorialWallpaperInfo $currentWallpaperInfo;
        public /* synthetic */ PictorialMediator $pictorialMediator;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialTipsUtil$clickDetail$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC07351 implements Runnable {
            public /* synthetic */ Intent $clickDetailIntent;
            public /* synthetic */ Context $context;

            @Override // java.lang.Runnable
            public final void run() {
                this.$clickDetailIntent.putExtra("click_action", "more");
                PictorialUtils.seePictorialDetails(this.$context, this.$clickDetailIntent, (ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class));
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.$pictorialMediator.callPictorialPage(6, this.$bundle)) {
                Intent intent = this.$clickDetailIntent;
                Context context = this.$context;
                RunnableC07351 runnableC07351 = new RunnableC07351();
                runnableC07351.$clickDetailIntent = intent;
                runnableC07351.$context = context;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(runnableC07351);
            }
            ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).brightBottomTxtClick(this.$currentWallpaperInfo);
        }
    }

    public static final void clickDetail(Context context, PictorialMediator pictorialMediator, KeyguardWallpaperInfo keyguardWallpaperInfo) {
        Intent clickDetailIntent;
        PictorialFactory pictorialFactory = pictorialMediator.getPictorialFactory();
        if (!(pictorialFactory instanceof OplusPictorialFactory) && !(pictorialFactory instanceof RmPictorialFactory)) {
            KgdLogUtil.i(TAG, "clickDetail isOplusPictorial not return");
            return;
        }
        if (!pictorialMediator.isPictorialTipsFeatherSupport() || !pictorialMediator.isSupportPictorialTips()) {
            KgdLogUtil.i(TAG, "clickDetail pictorial tips not allowed, return");
            return;
        }
        PictorialWallpaperInfo pictorialWallpaperInfo = keyguardWallpaperInfo instanceof PictorialWallpaperInfo ? (PictorialWallpaperInfo) keyguardWallpaperInfo : null;
        if (pictorialWallpaperInfo == null || (clickDetailIntent = pictorialWallpaperInfo.getClickDetailIntent()) == null) {
            return;
        }
        INSTANCE.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("wallpaperWebType", pictorialWallpaperInfo.getWallpaperWebType());
        bundle.putString("transparent", pictorialWallpaperInfo.getTransparent());
        bundle.putString("click_action", "more");
        bundle.putString("imageId", pictorialWallpaperInfo.getImageId());
        Object fileUri = pictorialWallpaperInfo.getFileUri();
        if (fileUri == null) {
            fileUri = "";
        }
        bundle.putString("fileUri", fileUri.toString());
        bundle.putString("txtGroupId", pictorialWallpaperInfo.getTxtGroupId());
        int intExtra = clickDetailIntent.getIntExtra("type", -1);
        bundle.putInt("type", intExtra);
        if (intExtra == 3) {
            bundle.putString("deepLink", pictorialWallpaperInfo.getDeepLink());
            bundle.putString("instantApp", pictorialWallpaperInfo.getInstantAppLink());
            bundle.putString("packageNameLink", pictorialWallpaperInfo.getPackageNameLink());
        }
        if (TextUtils.isEmpty(pictorialWallpaperInfo.getWallpaperId())) {
            bundle.putInt("category", StageCoordinatorExt.MIRAGE_ID_BASE);
            bundle.putString("webUrl", pictorialWallpaperInfo.getWebUrl());
        } else {
            bundle.putString("wallpaperId", pictorialWallpaperInfo.getWallpaperId());
            bundle.putInt("category", 10002);
            bundle.putString("webUrl", pictorialWallpaperInfo.getWallpaperWebUrl());
        }
        pictorialMediator.setSkipLockScreenUpdateForCaptionClick(true);
        ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).notifyPictorialFinish();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$pictorialMediator = pictorialMediator;
        anonymousClass1.$bundle = bundle;
        anonymousClass1.$currentWallpaperInfo = pictorialWallpaperInfo;
        anonymousClass1.$clickDetailIntent = clickDetailIntent;
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        PictorialUtils.runOnWorkThread(anonymousClass1);
    }

    public static final String getPictorialTips(PictorialMediator pictorialMediator, KeyguardWallpaperInfo keyguardWallpaperInfo, boolean z) {
        PictorialFactory pictorialFactory = pictorialMediator.getPictorialFactory();
        if (!(pictorialFactory instanceof OplusPictorialFactory) && !(pictorialFactory instanceof RmPictorialFactory)) {
            KgdLogUtil.i(TAG, "onWallpaperChange isOplusPictorial not return");
            return null;
        }
        if (keyguardWallpaperInfo instanceof PictorialWallpaperInfo) {
            PictorialWallpaperInfo pictorialWallpaperInfo = (PictorialWallpaperInfo) keyguardWallpaperInfo;
            if (pictorialWallpaperInfo.isPictorialType()) {
                StringBuilder sb = new StringBuilder();
                if (z) {
                    if (!TextUtils.isEmpty(pictorialWallpaperInfo.getTextTitle())) {
                        sb.append(StringsKt__StringsJVMKt.replace(pictorialWallpaperInfo.getTextTitle(), "  |", "", false));
                    } else if (!TextUtils.isEmpty(pictorialWallpaperInfo.getTextContent())) {
                        sb.append(pictorialWallpaperInfo.getTextContent());
                    }
                } else if (!TextUtils.isEmpty(pictorialWallpaperInfo.getWallpaperTitle())) {
                    sb.append(StringsKt__StringsJVMKt.replace(pictorialWallpaperInfo.getWallpaperTitle(), "  |", "", false));
                }
                return sb.toString();
            }
        }
        return null;
    }

    public static final boolean hasMore(KeyguardWallpaperInfo keyguardWallpaperInfo) {
        PictorialWallpaperInfo pictorialWallpaperInfo = keyguardWallpaperInfo instanceof PictorialWallpaperInfo ? (PictorialWallpaperInfo) keyguardWallpaperInfo : null;
        return (pictorialWallpaperInfo != null ? pictorialWallpaperInfo.getClickDetailIntent() : null) != null;
    }
}
