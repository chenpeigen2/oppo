package com.android.systemui.media.taptotransfer.receiver;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.view.View;
import android.view.WindowManager;
import androidx.core.graphics.ColorUtils;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.media.taptotransfer.receiver.ReceiverChipRippleView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaTttReceiverRippleController {
    public static final Companion Companion = new Companion();
    private final Context context;
    public float maxRippleHeight;
    public float maxRippleWidth;
    private final MediaTttReceiverLogger mediaTttReceiverLogger;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.taptotransfer.receiver.MediaTttReceiverRippleController$expandRipple$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements View.OnLayoutChangeListener {
        public /* synthetic */ boolean $isIconRipple;
        public /* synthetic */ MediaTttReceiverRippleController this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (view == null) {
                return;
            }
            ReceiverChipRippleView receiverChipRippleView = (ReceiverChipRippleView) view;
            boolean z = this.$isIconRipple;
            MediaTttReceiverRippleController mediaTttReceiverRippleController = this.this$0;
            if (z) {
                MediaTttReceiverRippleController.access$layoutIconRipple(mediaTttReceiverRippleController, receiverChipRippleView);
            } else {
                mediaTttReceiverRippleController.layoutRipple(receiverChipRippleView, false);
            }
            receiverChipRippleView.invalidate();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.taptotransfer.receiver.MediaTttReceiverRippleController$expandRipple$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements View.OnAttachStateChangeListener {
        public /* synthetic */ boolean $isIconRipple;
        public /* synthetic */ MediaTttReceiverRippleController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            ReceiverChipRippleView receiverChipRippleView = (ReceiverChipRippleView) view;
            boolean z = this.$isIconRipple;
            MediaTttReceiverRippleController mediaTttReceiverRippleController = this.this$0;
            if (z) {
                MediaTttReceiverRippleController.access$layoutIconRipple(mediaTttReceiverRippleController, receiverChipRippleView);
            } else {
                mediaTttReceiverRippleController.layoutRipple(receiverChipRippleView, false);
            }
            MediaTttReceiverLogger mediaTttReceiverLogger = this.this$0.mediaTttReceiverLogger;
            ReceiverChipRippleView.Companion companion = ReceiverChipRippleView.Companion;
            receiverChipRippleView.expandRipple(mediaTttReceiverLogger, null);
            receiverChipRippleView.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            view.setVisibility(8);
        }
    }

    public MediaTttReceiverRippleController(Context context, WindowManager windowManager, MediaTttReceiverLogger mediaTttReceiverLogger) {
        this.context = context;
        this.windowManager = windowManager;
        this.mediaTttReceiverLogger = mediaTttReceiverLogger;
    }

    public static final void access$layoutIconRipple(MediaTttReceiverRippleController mediaTttReceiverRippleController, ReceiverChipRippleView receiverChipRippleView) {
        Rect bounds = mediaTttReceiverRippleController.windowManager.getCurrentWindowMetrics().getBounds();
        float fHeight = bounds.height();
        float fWidth = bounds.width();
        float receiverIconSize$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = mediaTttReceiverRippleController.getReceiverIconSize$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() * 0.8f;
        receiverChipRippleView.getRippleShader().getRippleSize().setMaxSize(receiverIconSize$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, receiverIconSize$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core);
        receiverChipRippleView.setCenter(fWidth * 0.5f, (fHeight - (mediaTttReceiverRippleController.getReceiverIconSize$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() * 0.5f)) - mediaTttReceiverRippleController.getReceiverIconBottomMargin$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core());
        receiverChipRippleView.getRippleShader().setColor(ColorUtils.setAlphaComponent(mediaTttReceiverRippleController.getRippleColor(), 70));
    }

    private final int getRippleColor() {
        return ColorStateList.valueOf(Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColorAccent, 0, this.context)).withLStar(95.0f).getDefaultColor();
    }

    public final void collapseRipple(ReceiverChipRippleView receiverChipRippleView, Runnable runnable) {
        receiverChipRippleView.collapseRipple(this.mediaTttReceiverLogger, runnable);
    }

    public final void expandRipple(ReceiverChipRippleView receiverChipRippleView, boolean z) {
        if (receiverChipRippleView.rippleInProgress()) {
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$isIconRipple = z;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        receiverChipRippleView.addOnLayoutChangeListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$isIconRipple = z;
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        receiverChipRippleView.addOnAttachStateChangeListener(anonymousClass2);
    }

    public final void expandToInProgressState(ReceiverChipRippleView receiverChipRippleView, ReceiverChipRippleView receiverChipRippleView2) {
        expandRipple(receiverChipRippleView, false);
        expandRipple(receiverChipRippleView2, true);
    }

    public final void expandToSuccessState(ReceiverChipRippleView receiverChipRippleView, Runnable runnable) {
        layoutRipple(receiverChipRippleView, true);
        receiverChipRippleView.expandToFull(this.maxRippleHeight, this.mediaTttReceiverLogger, runnable);
    }

    public final int getReceiverIconBottomMargin$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.media_ttt_receiver_icon_bottom_margin);
    }

    public final int getReceiverIconSize$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.media_ttt_icon_size_receiver);
    }

    public final float getRippleSize$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return getReceiverIconSize$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() * 4.0f;
    }

    public final void layoutRipple(ReceiverChipRippleView receiverChipRippleView, boolean z) {
        Rect bounds = this.windowManager.getCurrentWindowMetrics().getBounds();
        float fHeight = bounds.height();
        float fWidth = bounds.width();
        if (z) {
            this.maxRippleHeight = fHeight * 2.0f;
            this.maxRippleWidth = 2.0f * fWidth;
        } else {
            this.maxRippleHeight = getRippleSize$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            this.maxRippleWidth = getRippleSize$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        }
        receiverChipRippleView.getRippleShader().getRippleSize().setMaxSize(this.maxRippleWidth, this.maxRippleHeight);
        receiverChipRippleView.setCenter(fWidth * 0.5f, fHeight);
        receiverChipRippleView.getRippleShader().setColor(ColorUtils.setAlphaComponent(getRippleColor(), 70));
    }
}
