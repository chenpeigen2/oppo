package com.oplusos.systemui.keyguard.view;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.R;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardTipsView extends FrameLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardTipsView";
    private KeyguardMarqueeView keyguardMarqueueView;
    private PictorialMediator pictorialMediator;
    public int type;
    private KeyguardWallpaperInfo wallpaperInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.keyguard.view.OplusKeyguardTipsView$onVisibilityChanged$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusKeyguardTipsView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardWallpaperInfo keyguardWallpaperInfo;
            int i;
            PictorialMediator pictorialMediator = this.this$0.pictorialMediator;
            if (pictorialMediator == null || (keyguardWallpaperInfo = this.this$0.wallpaperInfo) == null) {
                return;
            }
            Bundle bundle = new Bundle();
            if (pictorialMediator.getAutoPlaySwitchState() == 0) {
                bundle.putInt("category", 10002);
                i = 2;
            } else {
                bundle.putInt("category", StageCoordinatorExt.MIRAGE_ID_BASE);
                i = -1;
            }
            bundle.putString("eventname", "bright_bottom_txt_show");
            if (keyguardWallpaperInfo instanceof PictorialWallpaperInfo) {
                PictorialWallpaperInfo pictorialWallpaperInfo = (PictorialWallpaperInfo) keyguardWallpaperInfo;
                KgdLogUtil.i("PictorialMediator", "brightBottomTxtShow : Title = " + pictorialWallpaperInfo.getTextTitle() + " wallpaperTitle = " + pictorialWallpaperInfo.getWallpaperTitle());
                bundle.putString("groupId", pictorialWallpaperInfo.getGroupId());
                bundle.putString("imageId", pictorialWallpaperInfo.getImageId());
                bundle.putString("txtGroupId", pictorialWallpaperInfo.getTxtGroupId());
                bundle.putString("wallpaperWebType", pictorialWallpaperInfo.getWallpaperWebType());
                bundle.putString("transparent", pictorialWallpaperInfo.getTransparent());
                bundle.putInt("case", i);
                bundle.putString("wallpaperId", pictorialWallpaperInfo.getWallpaperId());
                bundle.putString("brightText", pictorialWallpaperInfo.getTextTitle());
            }
            pictorialMediator.reportStatisticData(bundle);
        }
    }

    public /* synthetic */ OplusKeyguardTipsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final String getText() {
        KeyguardMarqueeView keyguardMarqueeView = this.keyguardMarqueueView;
        if (keyguardMarqueeView != null) {
            return keyguardMarqueeView.getText();
        }
        return null;
    }

    public final int getType() {
        return this.type;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        syncMarqueeVisibility();
    }

    public final void onConfigChanged(Configuration configuration) {
        KeyguardMarqueeView keyguardMarqueeView = this.keyguardMarqueueView;
        if (keyguardMarqueeView != null) {
            keyguardMarqueeView.onConfigChanged(configuration);
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.keyguard_oplus_tips_view_margin_horizontal);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMarginStart(dimensionPixelSize);
            layoutParams2.setMarginEnd(dimensionPixelSize);
            layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.keyguard_oplus_tips_height);
            setLayoutParams(layoutParams2);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.keyguardMarqueueView = (KeyguardMarqueeView) findViewById(R.id.keyguard_marquee_view);
        syncMarqueeVisibility();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        KeyguardMarqueeView keyguardMarqueeView;
        super.onLayout(z, i, i2, i3, i4);
        if (getVisibility() != 0 || (keyguardMarqueeView = this.keyguardMarqueueView) == null) {
            return;
        }
        keyguardMarqueeView.refreshTextMarqueeIfNeed();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (Intrinsics.areEqual(view, this) && i == 0 && (this.wallpaperInfo instanceof PictorialWallpaperInfo)) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            PictorialUtils.runOnWorkThread(anonymousClass1);
        }
    }

    public final void refreshNoMarqueue(String str) {
        KeyguardMarqueeView keyguardMarqueeView = this.keyguardMarqueueView;
        if (keyguardMarqueeView != null) {
            keyguardMarqueeView.refreshNoMarqueue(str);
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        KeyguardMarqueeView keyguardMarqueeView = this.keyguardMarqueueView;
        if (keyguardMarqueeView != null) {
            keyguardMarqueeView.setAlpha(f);
        }
    }

    public final void setHasMore(boolean z) {
        KeyguardMarqueeView keyguardMarqueeView = this.keyguardMarqueueView;
        if (keyguardMarqueeView != null) {
            keyguardMarqueeView.setHasMore(z);
        }
    }

    public final void setInverseColorTextShadow(boolean z) {
        KeyguardMarqueeView keyguardMarqueeView = this.keyguardMarqueueView;
        if (keyguardMarqueeView != null) {
            keyguardMarqueeView.setInverseColorTextShadow(z);
        }
    }

    public final void setKeyguardWallpaperInfo(KeyguardWallpaperInfo keyguardWallpaperInfo) {
        this.wallpaperInfo = keyguardWallpaperInfo;
    }

    public final void setPictorialMediator(PictorialMediator pictorialMediator) {
        this.pictorialMediator = pictorialMediator;
    }

    public final void setText(int i, String str) {
        this.type = i;
        KeyguardMarqueeView keyguardMarqueeView = this.keyguardMarqueueView;
        if (keyguardMarqueeView != null) {
            keyguardMarqueeView.setText(str);
        }
        syncMarqueeVisibility();
    }

    public final void setTextColor(int i) {
        KeyguardMarqueeView keyguardMarqueeView = this.keyguardMarqueueView;
        if (keyguardMarqueeView != null) {
            keyguardMarqueeView.setTextColor(i);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        syncMarqueeVisibility();
    }

    public final void startMarqueue(String str) {
        KeyguardMarqueeView keyguardMarqueeView = this.keyguardMarqueueView;
        if (keyguardMarqueeView != null) {
            keyguardMarqueeView.startMarqueue(str);
        }
    }

    public final void stopMarqueue(String str) {
        KeyguardMarqueeView keyguardMarqueeView = this.keyguardMarqueueView;
        if (keyguardMarqueeView != null) {
            keyguardMarqueeView.stopMarqueue(str);
        }
    }

    public final void syncMarqueeVisibility() {
        KeyguardMarqueeView keyguardMarqueeView = this.keyguardMarqueueView;
        if (keyguardMarqueeView == null) {
            return;
        }
        boolean z = getVisibility() == 0 && !TextUtils.isEmpty(keyguardMarqueeView.getText());
        if ((keyguardMarqueeView.getVisibility() == 0) == z) {
            return;
        }
        keyguardMarqueeView.setVisibility(z ? 0 : 8);
    }

    public OplusKeyguardTipsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public OplusKeyguardTipsView(Context context) {
        this(context, null, 0, 6, null);
    }

    public OplusKeyguardTipsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
