package com.oplus.systemui.notification.extbutton.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.systemui.notification.extbutton.model.ExtButtonInfo;
import com.oplus.systemui.notification.extbutton.model.NotificationExtButtonEntry;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationExtButtonView extends FrameLayout {
    public static final Companion Companion = new Companion();
    private SwipeGeometry appliedSwipeGeometry;
    private LinearLayout buttonsRow;
    private View contentView;
    private TextView firstButton;
    private TextView promptView;
    private TextView secondButton;
    private EdgeInsetScrimDrawable smoothScrimDrawable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EdgeInsetScrimDrawable extends Drawable {
        private final Rect drawBounds = new Rect();
        private final GradientDrawable shape;

        public EdgeInsetScrimDrawable(GradientDrawable gradientDrawable) {
            this.shape = gradientDrawable;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (getBounds().isEmpty()) {
                return;
            }
            this.drawBounds.set(getBounds());
            int i = 0;
            if (!ScrimUtil.isBPAnimLevel(false) && !ScrimUtil.isBAnimLevel(false)) {
                i = 1;
            }
            if (i != 0) {
                this.drawBounds.inset(i, i);
            }
            if (this.drawBounds.width() <= 0 || this.drawBounds.height() <= 0) {
                return;
            }
            this.shape.setBounds(this.drawBounds);
            this.shape.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        @Deprecated
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.shape.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.shape.setColorFilter(colorFilter);
        }

        public final void setCornerRadii(float[] fArr) {
            float[] cornerRadii = this.shape.getCornerRadii();
            if (cornerRadii == null || !Arrays.equals(cornerRadii, fArr)) {
                this.shape.setCornerRadii(fArr);
                invalidateSelf();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView$bindButton$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ExtButtonInfo $button;
        public /* synthetic */ Function1 $onButtonClick;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$onButtonClick.invoke(this.$button);
        }
    }

    public /* synthetic */ NotificationExtButtonView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ void bind$default(NotificationExtButtonView notificationExtButtonView, NotificationExtButtonEntry notificationExtButtonEntry, Function1 function1, int i) {
        boolean z = (i & 2) == 0;
        if ((i & 4) != 0) {
            function1 = new NotificationExtButtonView$$ExternalSyntheticLambda0();
        }
        notificationExtButtonView.bind(notificationExtButtonEntry, z, function1);
    }

    public static void bindButton(TextView textView, ExtButtonInfo extButtonInfo, Function1 function1, boolean z) {
        if (extButtonInfo == null) {
            textView.setText((CharSequence) null);
            textView.setEnabled(false);
            textView.setOnClickListener(null);
            return;
        }
        textView.setText(extButtonInfo.getName());
        textView.setEnabled(true);
        if (z) {
            textView.setOnClickListener(null);
            textView.setClickable(false);
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onButtonClick = function1;
        anonymousClass1.$button = extButtonInfo;
        VarHandle.storeStoreFence();
        textView.setOnClickListener(anonymousClass1);
    }

    public final void applyMaterialTextColor(int i) {
        TextView textView = this.promptView;
        if (textView != null) {
            textView.setTextColor(i);
        }
        TextView textView2 = this.firstButton;
        if (textView2 != null) {
            textView2.setTextColor(i);
        }
        TextView textView3 = this.secondButton;
        if (textView3 != null) {
            textView3.setTextColor(i);
        }
    }

    public final void bind(NotificationExtButtonEntry notificationExtButtonEntry, boolean z, Function1 function1) {
        this.appliedSwipeGeometry = null;
        TextView textView = this.promptView;
        if (textView != null) {
            textView.setText(notificationExtButtonEntry.getPrompt());
        }
        TextView textView2 = this.firstButton;
        if (textView2 != null) {
            bindButton(textView2, (ExtButtonInfo) CollectionsKt___CollectionsKt.getOrNull(notificationExtButtonEntry.getButtons(), 0), function1, z);
        }
        TextView textView3 = this.secondButton;
        if (textView3 != null) {
            bindButton(textView3, (ExtButtonInfo) CollectionsKt___CollectionsKt.getOrNull(notificationExtButtonEntry.getButtons(), 1), function1, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.appliedSwipeGeometry = null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.contentView = findViewById(R.id.notification_ext_button_content);
        this.promptView = (TextView) findViewById(R.id.notification_ext_button_prompt);
        this.buttonsRow = (LinearLayout) findViewById(R.id.notification_ext_button_buttons);
        this.firstButton = (TextView) findViewById(R.id.notification_ext_button_button_1);
        this.secondButton = (TextView) findViewById(R.id.notification_ext_button_button_2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            this.appliedSwipeGeometry = null;
        }
    }

    public final void unbind() {
        this.appliedSwipeGeometry = null;
        TextView textView = this.promptView;
        if (textView != null) {
            textView.setText((CharSequence) null);
        }
        TextView textView2 = this.firstButton;
        if (textView2 != null) {
            textView2.setOnClickListener(null);
        }
        TextView textView3 = this.secondButton;
        if (textView3 != null) {
            textView3.setOnClickListener(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateSwipeGeometry(float r8, float r9) {
        /*
            r7 = this;
            r0 = 0
            r7.setClipBounds(r0)
            r1 = 0
            int r2 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r2 >= 0) goto La
            r9 = r1
        La:
            android.view.View r2 = r7.contentView
            if (r2 != 0) goto Lf
            goto L31
        Lf:
            com.oplus.systemui.notification.extbutton.ui.SwipeGeometry r3 = r7.appliedSwipeGeometry
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L1f
            float r6 = r3.getTranslationX()
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L1f
            r6 = r5
            goto L20
        L1f:
            r6 = r4
        L20:
            if (r3 == 0) goto L2c
            float r3 = r3.getCornerRadius()
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 != 0) goto L2c
            r3 = r5
            goto L2d
        L2c:
            r3 = r4
        L2d:
            if (r6 != 0) goto L32
            if (r3 != 0) goto L32
        L31:
            return
        L32:
            if (r6 == 0) goto L37
            r2.setTranslationX(r8)
        L37:
            if (r3 == 0) goto La1
            com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView$EdgeInsetScrimDrawable r3 = r7.smoothScrimDrawable
            if (r3 == 0) goto L47
            android.graphics.drawable.Drawable r6 = r2.getBackground()
            if (r6 != r3) goto L44
            goto L45
        L44:
            r3 = r0
        L45:
            if (r3 != 0) goto L7a
        L47:
            android.content.Context r3 = r7.getContext()
            r6 = 17170445(0x106000d, float:2.461195E-38)
            android.graphics.drawable.Drawable r3 = com.oplus.systemui.notification.base.radius.SmoothRoundExKt.getSmoothDrawable(r3, r6)
            if (r3 == 0) goto L59
            android.graphics.drawable.Drawable r3 = r3.mutate()
            goto L5a
        L59:
            r3 = r0
        L5a:
            boolean r6 = r3 instanceof android.graphics.drawable.GradientDrawable
            if (r6 == 0) goto L61
            r0 = r3
            android.graphics.drawable.GradientDrawable r0 = (android.graphics.drawable.GradientDrawable) r0
        L61:
            if (r0 != 0) goto L6b
            android.graphics.drawable.GradientDrawable r0 = new android.graphics.drawable.GradientDrawable
            r0.<init>()
            r0.setShape(r5)
        L6b:
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            r0.setColor(r3)
            com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView$EdgeInsetScrimDrawable r3 = new com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView$EdgeInsetScrimDrawable
            r3.<init>(r0)
            r2.setBackground(r3)
            r7.smoothScrimDrawable = r3
        L7a:
            int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r0 >= 0) goto L80
            r0 = r1
            goto L81
        L80:
            r0 = r9
        L81:
            r6 = 8
            float[] r6 = new float[r6]
            r6[r5] = r1
            r6[r4] = r1
            r4 = 2
            r6[r4] = r1
            r4 = 3
            r6[r4] = r1
            r1 = 4
            r6[r1] = r0
            r1 = 5
            r6[r1] = r0
            r1 = 6
            r6[r1] = r0
            r1 = 7
            r6[r1] = r0
            r3.setCornerRadii(r6)
            r2.invalidate()
        La1:
            com.oplus.systemui.notification.extbutton.ui.SwipeGeometry r0 = new com.oplus.systemui.notification.extbutton.ui.SwipeGeometry
            r0.<init>(r8, r9)
            r7.appliedSwipeGeometry = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView.updateSwipeGeometry(float, float):void");
    }

    public NotificationExtButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public NotificationExtButtonView(Context context) {
        this(context, null, 0, 6, null);
    }

    public NotificationExtButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
