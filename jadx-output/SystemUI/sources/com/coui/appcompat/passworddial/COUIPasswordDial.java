package com.coui.appcompat.passworddial;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.passworddial.COUIPasswordDial;
import com.coui.appcompat.passworddial.PasswordDialSideStyle;
import com.coui.appcompat.passworddial.gesture.MediumFoldAlignShiftDirection;
import com.coui.appcompat.passworddial.gesture.PasswordDialGestureLog;
import com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController;
import com.coui.appcompat.passworddial.key.PasswordDialIconKeyView;
import com.coui.appcompat.passworddial.key.PasswordDialKeyView;
import com.coui.appcompat.passworddial.key.PasswordDialMatrixLayout;
import com.coui.appcompat.passworddial.olivelink.PasswordDialDeleteKeyVisibilityParams;
import com.coui.appcompat.passworddial.olivelink.PasswordDialDeleteKeyVisibilityParamsHolder;
import com.coui.iola.SpringData;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputViewController$passwordDialClickItemListener$1;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.utrace.lib.HLogConst;
import com.support.passworddial.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUIPasswordDial extends FrameLayout {
    public static final Companion Companion = new Companion();
    private PasswordDialOnClickItemListener clickListener;
    private MediumFoldHorizontalAlign currentMediumFoldAlign;
    private FloatValueHolder deleteAlphaHolder;
    private COUISpringAnimation deleteAlphaSpring;
    public boolean deleteKeyShown;
    private PasswordDialIconKeyView deleteKeyView;
    public boolean deleteKeyVisibilityAnimating;
    public int deleteShowTraceMount;
    public long deleteShowTraceSeq;
    private final HashSet<String> deleteTraceFaults;
    public int deleteTraceMount;
    public long deleteTraceSeq;
    private String deleteTraceStage;
    public boolean enterAnimRequested;
    public boolean idleAutoExpandPosted;
    private final Runnable idleAutoExpandRunnable;
    public int keyRenderMode;
    private Integer keyShaderBlendColor;
    public int keyboardNumberTextColor;
    public final float keyboardNumberTextSize;
    public PasswordDialSideStyle mDeleteStyle;
    public final PasswordDialMatrixLayout matrix;
    private MediumFoldHorizontalAlignOffsets mediumFoldAlignOffsets;
    public int numberBackgroundColor;
    private PasswordDialChainRevealListener pendingChainRevealListener;
    private Drawable pendingDeleteDrawable;
    private List<? extends View> pendingFooterRevealTargets;
    public boolean pendingGestureDebugOverlay;
    private View pendingGestureRevealPanel;
    private View pendingGestureTouchHost;
    public boolean pendingShowExpandedImmediately;
    private PasswordDialProgressiveController progressiveController;
    private final ArrayList<TextView> progressiveKeyViews;
    public int resolvedKeyRenderMode;
    public int sideBackgroundColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class MediumFoldHorizontalAlign {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MediumFoldHorizontalAlign[] $VALUES;
        public static final MediumFoldHorizontalAlign CENTER;
        public static final Companion Companion;
        public static final MediumFoldHorizontalAlign LEFT;
        public static final MediumFoldHorizontalAlign RIGHT;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final int resolveDefaultOffsetPx(int i, MediumFoldHorizontalAlign mediumFoldHorizontalAlign) {
                return MediumFoldHorizontalAlignOffsets.Companion.fromHostWidth(i).resolveOffsetPx(mediumFoldHorizontalAlign);
            }

            @Deprecated
            public final int resolveOffsetPx(int i, MediumFoldHorizontalAlign mediumFoldHorizontalAlign) {
                return resolveDefaultOffsetPx(i, mediumFoldHorizontalAlign);
            }

            public final MediumFoldAlignShiftDirection resolveShiftDirectionFromOffsets$coui_support_passworddial_release(int i, int i2) {
                return i2 < i ? MediumFoldAlignShiftDirection.TOWARD_LEFT : i2 > i ? MediumFoldAlignShiftDirection.TOWARD_RIGHT : MediumFoldAlignShiftDirection.NONE;
            }
        }

        static {
            MediumFoldHorizontalAlign mediumFoldHorizontalAlign = new MediumFoldHorizontalAlign("LEFT", 0);
            LEFT = mediumFoldHorizontalAlign;
            MediumFoldHorizontalAlign mediumFoldHorizontalAlign2 = new MediumFoldHorizontalAlign("CENTER", 1);
            CENTER = mediumFoldHorizontalAlign2;
            MediumFoldHorizontalAlign mediumFoldHorizontalAlign3 = new MediumFoldHorizontalAlign("RIGHT", 2);
            RIGHT = mediumFoldHorizontalAlign3;
            MediumFoldHorizontalAlign[] mediumFoldHorizontalAlignArr = {mediumFoldHorizontalAlign, mediumFoldHorizontalAlign2, mediumFoldHorizontalAlign3};
            $VALUES = mediumFoldHorizontalAlignArr;
            $ENTRIES = EnumEntriesKt.enumEntries(mediumFoldHorizontalAlignArr);
            Companion = new Companion();
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static MediumFoldHorizontalAlign valueOf(String str) {
            return (MediumFoldHorizontalAlign) Enum.valueOf(MediumFoldHorizontalAlign.class, str);
        }

        public static MediumFoldHorizontalAlign[] values() {
            return (MediumFoldHorizontalAlign[]) $VALUES.clone();
        }
    }

    /* renamed from: $r8$lambda$-XJKtJicXKvnRFantTJLwNcnEXY, reason: not valid java name */
    public static void m8909$r8$lambda$XJKtJicXKvnRFantTJLwNcnEXY(COUIPasswordDial cOUIPasswordDial, int i) {
        PasswordDialOnClickItemListener passwordDialOnClickItemListener = cOUIPasswordDial.clickListener;
        if (passwordDialOnClickItemListener != null) {
            ((OplusKeyguardPinBaseInputViewController$passwordDialClickItemListener$1) passwordDialOnClickItemListener).this$0.mKeyboardClickItemListener.onClickNumber(i);
        }
    }

    /* renamed from: $r8$lambda$Cug2KAWVIsJ6RbGF9XXyfMOaD-w, reason: not valid java name */
    public static void m8910$r8$lambda$Cug2KAWVIsJ6RbGF9XXyfMOaDw(COUIPasswordDial cOUIPasswordDial) {
        PasswordDialOnClickItemListener passwordDialOnClickItemListener = cOUIPasswordDial.clickListener;
        if (passwordDialOnClickItemListener != null) {
            ((OplusKeyguardPinBaseInputViewController$passwordDialClickItemListener$1) passwordDialOnClickItemListener).this$0.mKeyboardClickItemListener.onClickRight();
        }
    }

    /* renamed from: $r8$lambda$a7hluZAZu-viUxFhw99hXoqEEBs, reason: not valid java name */
    public static void m8911$r8$lambda$a7hluZAZuviUxFhw99hXoqEEBs(COUIPasswordDial cOUIPasswordDial) {
        PasswordDialProgressiveController passwordDialProgressiveController;
        cOUIPasswordDial.idleAutoExpandPosted = false;
        if (cOUIPasswordDial.enterAnimRequested || (passwordDialProgressiveController = cOUIPasswordDial.progressiveController) == null) {
            return;
        }
        passwordDialProgressiveController.expandIfIdleAndCollapsed$coui_support_passworddial_release();
    }

    public static void $r8$lambda$gGB3Frbg8GhvhbAll5g8N13mMHg(COUIPasswordDial cOUIPasswordDial, PasswordDialIconKeyView passwordDialIconKeyView, boolean z, float f) {
        if (z) {
            if (cOUIPasswordDial.deleteShowTraceSeq == cOUIPasswordDial.deleteTraceSeq && cOUIPasswordDial.deleteShowTraceMount == cOUIPasswordDial.deleteTraceMount) {
                traceDeleteState$default(cOUIPasswordDial, "CANCEL", "source=show", 4);
                return;
            }
            return;
        }
        boolean z2 = cOUIPasswordDial.deleteKeyShown;
        if (!z2 && f <= 0.0f) {
            cOUIPasswordDial.finishDeleteKeyHideAnimation(passwordDialIconKeyView, cOUIPasswordDial.deleteTraceSeq, cOUIPasswordDial.deleteTraceMount);
            return;
        }
        if (!z2 || f < 0.999f) {
            return;
        }
        passwordDialIconKeyView.setAlpha(1.0f);
        cOUIPasswordDial.syncDeleteAlphaHolder(passwordDialIconKeyView);
        cOUIPasswordDial.setDeleteKeyVisibilityAnimating(false);
        if (cOUIPasswordDial.deleteShowTraceSeq == cOUIPasswordDial.deleteTraceSeq && cOUIPasswordDial.deleteShowTraceMount == cOUIPasswordDial.deleteTraceMount) {
            cOUIPasswordDial.deleteTraceStage = "idle";
        }
        traceDeleteState$default(cOUIPasswordDial, "RESULT", "source=show origin=" + cOUIPasswordDial.deleteShowTraceSeq + '/' + cOUIPasswordDial.deleteShowTraceMount, 4);
    }

    public static void $r8$lambda$oC_9k99tZeLrPx7jiy2phmTIYP4(final int i, final long j, final COUIPasswordDial cOUIPasswordDial, final PasswordDialIconKeyView passwordDialIconKeyView) {
        cOUIPasswordDial.traceDeleteHideStep(i, "post", j);
        COUISpringAnimation cOUISpringAnimation = cOUIPasswordDial.deleteAlphaSpring;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        passwordDialIconKeyView.setAlpha(1.0f);
        if (j == cOUIPasswordDial.deleteTraceSeq && i == cOUIPasswordDial.deleteTraceMount) {
            cOUIPasswordDial.deleteTraceStage = "waitScale";
        }
        passwordDialIconKeyView.runAfterTouchScaleSettled$coui_support_passworddial_release(new Function0() { // from class: com.coui.appcompat.passworddial.COUIPasswordDial$startDeleteKeyHideAfterPressSettled$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                COUIPasswordDial cOUIPasswordDial2 = cOUIPasswordDial;
                long j2 = j;
                int i2 = i;
                COUIPasswordDial.Companion companion = COUIPasswordDial.Companion;
                cOUIPasswordDial2.traceDeleteHideStep(i2, SurfaceAnimValueHolder.PROPERTY_SCALE, j2);
                long j3 = j;
                COUIPasswordDial cOUIPasswordDial3 = cOUIPasswordDial;
                if (j3 == cOUIPasswordDial3.deleteTraceSeq && i == cOUIPasswordDial3.deleteTraceMount) {
                    cOUIPasswordDial3.deleteTraceStage = "waitVisual";
                }
                final PasswordDialIconKeyView passwordDialIconKeyView2 = passwordDialIconKeyView;
                final COUIPasswordDial cOUIPasswordDial4 = cOUIPasswordDial;
                final long j4 = j;
                final int i3 = i;
                passwordDialIconKeyView2.runAfterPressVisualsSettledForHide$coui_support_passworddial_release(new Function0() { // from class: com.coui.appcompat.passworddial.COUIPasswordDial$startDeleteKeyHideAfterPressSettled$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        COUIPasswordDial cOUIPasswordDial5 = cOUIPasswordDial4;
                        long j5 = j4;
                        int i4 = i3;
                        COUIPasswordDial.Companion companion2 = COUIPasswordDial.Companion;
                        cOUIPasswordDial5.traceDeleteHideStep(i4, "visual", j5);
                        cOUIPasswordDial4.finishDeleteKeyHideAnimation(passwordDialIconKeyView2, j4, i3);
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    public static void $r8$lambda$pEt7z8WS9FQldEjnp8b1m9Y7xLM(COUIPasswordDial cOUIPasswordDial) {
        if (cOUIPasswordDial.idleAutoExpandPosted) {
            cOUIPasswordDial.post(cOUIPasswordDial.idleAutoExpandRunnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public COUIPasswordDial(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        ArrayList<TextView> arrayList = new ArrayList<>(10);
        this.progressiveKeyViews = arrayList;
        this.deleteTraceStage = "idle";
        this.deleteTraceFaults = new HashSet<>();
        COUIPasswordDial$$ExternalSyntheticLambda0 cOUIPasswordDial$$ExternalSyntheticLambda0 = new COUIPasswordDial$$ExternalSyntheticLambda0(1);
        cOUIPasswordDial$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.idleAutoExpandRunnable = cOUIPasswordDial$$ExternalSyntheticLambda0;
        this.pendingFooterRevealTargets = CollectionsKt__CollectionsKt.emptyList();
        this.currentMediumFoldAlign = MediumFoldHorizontalAlign.CENTER;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIPasswordDial, i, i2);
        this.keyboardNumberTextColor = typedArrayObtainStyledAttributes.getColor(3, 0);
        int color = typedArrayObtainStyledAttributes.getColor(2, 0);
        this.numberBackgroundColor = color;
        this.sideBackgroundColor = typedArrayObtainStyledAttributes.getColor(5, color);
        this.keyRenderMode = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.keyboardNumberTextSize = typedArrayObtainStyledAttributes.getDimension(4, getResources().getDimension(R.dimen.coui_password_dial_key_text_size));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        if (drawable != null) {
            this.pendingDeleteDrawable = drawable;
        }
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout.inflate(context, R.layout.coui_password_dial, this);
        this.matrix = (PasswordDialMatrixLayout) findViewById(R.id.password_dial_matrix);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        arrayList.add(findViewById(R.id.password_dial_key_00));
        arrayList.add(findViewById(R.id.password_dial_key_01));
        arrayList.add(findViewById(R.id.password_dial_key_02));
        arrayList.add(findViewById(R.id.password_dial_key_10));
        arrayList.add(findViewById(R.id.password_dial_key_11));
        arrayList.add(findViewById(R.id.password_dial_key_12));
        arrayList.add(findViewById(R.id.password_dial_key_20));
        arrayList.add(findViewById(R.id.password_dial_key_21));
        arrayList.add(findViewById(R.id.password_dial_key_22));
        arrayList.add(findViewById(R.id.password_dial_key_31));
        PasswordDialIconKeyView passwordDialIconKeyView = (PasswordDialIconKeyView) findViewById(R.id.password_dial_key_32);
        this.deleteKeyView = passwordDialIconKeyView;
        if (passwordDialIconKeyView != null) {
            passwordDialIconKeyView.setDeleteKeyHideRequested$coui_support_passworddial_release(new Function0() { // from class: com.coui.appcompat.passworddial.COUIPasswordDial$wireDeleteKeyHideReleaseGate$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    COUIPasswordDial cOUIPasswordDial = this.this$0;
                    return Boolean.valueOf(!cOUIPasswordDial.deleteKeyShown || cOUIPasswordDial.deleteKeyVisibilityAnimating);
                }
            });
        }
        Drawable drawable2 = this.pendingDeleteDrawable;
        drawable2 = drawable2 == null ? getContext().getDrawable(R.drawable.ic_coui_number_keyboard_launhcer_delete) : drawable2;
        if (drawable2 != null) {
            setDeleteStyle(drawable2);
        } else {
            PasswordDialSideStyle.Builder builder = new PasswordDialSideStyle.Builder();
            PasswordDialIconKeyView passwordDialIconKeyView2 = this.deleteKeyView;
            this.mDeleteStyle = builder.drawable(passwordDialIconKeyView2 != null ? passwordDialIconKeyView2.getDrawable() : null).description(getContext().getString(R.string.coui_number_keyboard_delete)).type(1).build();
        }
        this.pendingDeleteDrawable = null;
        if (this.keyboardNumberTextSize > 0.0f) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((TextView) obj).setTextSize(0, this.keyboardNumberTextSize);
            }
        }
        applyNumberTextColor();
        applyKeyRenderModeToKeys();
        setDeleteKeyShown(false, false);
        int[] iArr = {R.id.password_dial_key_00, 1, R.id.password_dial_key_01, 2, R.id.password_dial_key_02, 3, R.id.password_dial_key_10, 4, R.id.password_dial_key_11, 5, R.id.password_dial_key_12, 6, R.id.password_dial_key_20, 7, R.id.password_dial_key_21, 8, R.id.password_dial_key_22, 9, R.id.password_dial_key_31, 0};
        for (int i4 = 0; i4 < 20; i4 += 2) {
            int i5 = iArr[i4];
            int i6 = iArr[i4 + 1];
            TextView textView = (TextView) findViewById(i5);
            COUIPasswordDial$$ExternalSyntheticLambda5 cOUIPasswordDial$$ExternalSyntheticLambda5 = new COUIPasswordDial$$ExternalSyntheticLambda5();
            cOUIPasswordDial$$ExternalSyntheticLambda5.f$0 = this;
            cOUIPasswordDial$$ExternalSyntheticLambda5.f$1 = i6;
            VarHandle.storeStoreFence();
            textView.setOnClickListener(cOUIPasswordDial$$ExternalSyntheticLambda5);
        }
        PasswordDialIconKeyView passwordDialIconKeyView3 = this.deleteKeyView;
        if (passwordDialIconKeyView3 != null) {
            COUIPasswordDial$$ExternalSyntheticLambda6 cOUIPasswordDial$$ExternalSyntheticLambda6 = new COUIPasswordDial$$ExternalSyntheticLambda6();
            cOUIPasswordDial$$ExternalSyntheticLambda6.f$0 = this;
            VarHandle.storeStoreFence();
            passwordDialIconKeyView3.setOnClickListener(cOUIPasswordDial$$ExternalSyntheticLambda6);
        }
    }

    public static void applyDeleteKeyShownImmediate(PasswordDialIconKeyView passwordDialIconKeyView, boolean z) {
        if (z) {
            passwordDialIconKeyView.setVisibility(0);
            passwordDialIconKeyView.setAlpha(1.0f);
            passwordDialIconKeyView.setEnabled(true);
            passwordDialIconKeyView.setClickable(true);
            passwordDialIconKeyView.setTouchDeformEnabled(true);
            passwordDialIconKeyView.setImportantForAccessibility(1);
            return;
        }
        passwordDialIconKeyView.setVisibility(8);
        passwordDialIconKeyView.setAlpha(0.0f);
        passwordDialIconKeyView.setEnabled(false);
        passwordDialIconKeyView.setClickable(false);
        passwordDialIconKeyView.setTouchDeformEnabled(false);
        passwordDialIconKeyView.setImportantForAccessibility(4);
    }

    private final void setDeleteKeyVisibilityAnimating(boolean z) {
        this.deleteKeyVisibilityAnimating = z;
        if (this.progressiveController == null && isAttachedToWindow()) {
            ensureProgressiveController();
        }
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController != null) {
            passwordDialProgressiveController.setDeleteKeyVisibilityAnimating(z);
        }
    }

    public static /* synthetic */ void traceDeleteState$default(COUIPasswordDial cOUIPasswordDial, String str, String str2, int i) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        cOUIPasswordDial.traceDeleteState(str, str2, false);
    }

    public final void applyDeleteTint() {
        PasswordDialIconKeyView passwordDialIconKeyView;
        int i = this.keyboardNumberTextColor;
        if (i == 0 || (passwordDialIconKeyView = this.deleteKeyView) == null) {
            return;
        }
        passwordDialIconKeyView.setImageTintList(ColorStateList.valueOf(i));
        if (this.deleteKeyShown && passwordDialIconKeyView.getVisibility() == 0) {
            passwordDialIconKeyView.setImageAlpha(255);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applyKeyRenderModeToKeys() {
        /*
            r9 = this;
            int r0 = r9.keyRenderMode
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L8
        L6:
            r0 = r2
            goto L29
        L8:
            com.coui.appcompat.passworddial.gesture.PasswordDialAnimationLevelGate r0 = com.coui.appcompat.passworddial.gesture.PasswordDialAnimationLevelGate.INSTANCE
            r0.getClass()
            com.coui.appcompat.COUIMaterialStateManager r0 = com.coui.appcompat.COUIMaterialStateManager.INSTANCE
            boolean r0 = r0.isLowAnimationLevel()
            if (r0 == 0) goto L16
            goto L6
        L16:
            com.coui.appcompat.uiutil.AnimLevel r0 = com.coui.appcompat.uiutil.AnimLevel.MID_END
            boolean r0 = com.coui.appcompat.uiutil.UIUtil.confirmLevelAnim(r0)
            if (r0 != 0) goto L1f
            goto L6
        L1f:
            com.coui.appcompat.COUIMaterialEffect r0 = com.coui.appcompat.COUIMaterialEffect.INSTANCE
            boolean r0 = com.coui.appcompat.COUIEffectVersionUtil.isMaterialVersion()
            if (r0 != 0) goto L28
            goto L6
        L28:
            r0 = r1
        L29:
            r9.resolvedKeyRenderMode = r0
            int r3 = r9.sideBackgroundColor
            if (r3 == 0) goto L30
            goto L32
        L30:
            int r3 = r9.numberBackgroundColor
        L32:
            if (r0 != r2) goto L35
            goto L36
        L35:
            r2 = r1
        L36:
            java.lang.Integer r0 = r9.keyShaderBlendColor
            com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController r4 = r9.progressiveController
            if (r4 == 0) goto L3f
            r4.setSolidRenderMode(r2)
        L3f:
            com.coui.appcompat.passworddial.key.PasswordDialMatrixLayout r4 = r9.matrix
            r5 = 0
            if (r4 != 0) goto L45
            r4 = r5
        L45:
            int r4 = r4.getChildCount()
        L49:
            if (r1 >= r4) goto L99
            com.coui.appcompat.passworddial.key.PasswordDialMatrixLayout r6 = r9.matrix
            if (r6 != 0) goto L50
            r6 = r5
        L50:
            android.view.View r6 = r6.getChildAt(r1)
            boolean r7 = r6 instanceof com.coui.appcompat.passworddial.key.PasswordDialKeyView
            if (r7 == 0) goto L75
            com.coui.appcompat.passworddial.key.PasswordDialKeyView r6 = (com.coui.appcompat.passworddial.key.PasswordDialKeyView) r6
            r6.setPressScaleOnly$coui_support_passworddial_release(r2)
            r7 = r2 ^ 1
            r6.setMaterialEffectsEnabled(r7)
            int r7 = r9.resolvedKeyRenderMode
            int r8 = r9.numberBackgroundColor
            r6.applyDialMaterialStyle$coui_support_passworddial_release(r7, r8)
            if (r2 != 0) goto L96
            if (r0 == 0) goto L96
            int r7 = r0.intValue()
            r6.setShaderBlendColor$coui_support_passworddial_release(r7)
            goto L96
        L75:
            boolean r7 = r6 instanceof com.coui.appcompat.passworddial.key.PasswordDialIconKeyView
            if (r7 == 0) goto L96
            com.coui.appcompat.passworddial.key.PasswordDialIconKeyView r6 = (com.coui.appcompat.passworddial.key.PasswordDialIconKeyView) r6
            r6.setPressScaleOnly$coui_support_passworddial_release(r2)
            r6.setLightweightPressFeedbackEnabled$coui_support_passworddial_release(r2)
            r7 = r2 ^ 1
            r6.setMaterialEffectsEnabled(r7)
            int r7 = r9.resolvedKeyRenderMode
            r6.applyDialMaterialStyle$coui_support_passworddial_release(r7, r3)
            if (r2 != 0) goto L96
            if (r0 == 0) goto L96
            int r7 = r0.intValue()
            r6.setShaderBlendColor$coui_support_passworddial_release(r7)
        L96:
            int r1 = r1 + 1
            goto L49
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.COUIPasswordDial.applyKeyRenderModeToKeys():void");
    }

    public final void applyMediumFoldHorizontalOffset(MediumFoldHorizontalAlign mediumFoldHorizontalAlign, int i, boolean z, Function0 function0) {
        if (isAttachedToWindow()) {
            ensureProgressiveController();
        }
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController == null) {
            return;
        }
        MediumFoldAlignShiftDirection mediumFoldAlignShiftDirectionResolveShiftDirectionFromOffsets$coui_support_passworddial_release = MediumFoldHorizontalAlign.Companion.resolveShiftDirectionFromOffsets$coui_support_passworddial_release(MathKt.roundToInt(passwordDialProgressiveController.resolvePrimaryKeyTranslationXForAlign()), i);
        this.currentMediumFoldAlign = mediumFoldHorizontalAlign;
        if (z) {
            passwordDialProgressiveController.animateMediumFoldAlignTo(i, mediumFoldAlignShiftDirectionResolveShiftDirectionFromOffsets$coui_support_passworddial_release, function0);
            return;
        }
        passwordDialProgressiveController.snapMediumFoldAlignTo(i);
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void applyNumberTextColor() {
        if (this.keyboardNumberTextColor == 0) {
            return;
        }
        ArrayList<TextView> arrayList = this.progressiveKeyViews;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TextView textView = arrayList.get(i);
            i++;
            textView.setTextColor(this.keyboardNumberTextColor);
        }
        applyDeleteTint();
    }

    public final void bindUnlockGesture(View view, View view2, List<? extends View> list) {
        this.pendingGestureTouchHost = view;
        this.pendingGestureRevealPanel = view2;
        this.pendingFooterRevealTargets = list;
        if (this.progressiveController == null && isAttachedToWindow()) {
            ensureProgressiveController();
        }
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController != null) {
            passwordDialProgressiveController.bindUnlockGesture(view, view2, list);
        }
        if (!this.pendingGestureDebugOverlay) {
            PasswordDialGestureLog.INSTANCE.getClass();
            if (!PasswordDialGestureLog.paramsGestureDebugEnabled) {
                return;
            }
        }
        PasswordDialProgressiveController passwordDialProgressiveController2 = this.progressiveController;
        if (passwordDialProgressiveController2 != null) {
            passwordDialProgressiveController2.setGestureDebugOverlayEnabled(true);
        }
        this.pendingGestureDebugOverlay = false;
    }

    public final void cancelIdleAutoExpand() {
        this.enterAnimRequested = false;
        if (this.idleAutoExpandPosted) {
            this.idleAutoExpandPosted = false;
            removeCallbacks(this.idleAutoExpandRunnable);
        }
    }

    public final void checkDeleteTraceState$coui_support_passworddial_release(String str) {
        Drawable drawable;
        PasswordDialIconKeyView passwordDialIconKeyView = this.deleteKeyView;
        if (passwordDialIconKeyView != null && this.deleteKeyShown && !this.deleteKeyVisibilityAnimating && isAttachedToWindow() && isShown() && getAlpha() > 0.001f) {
            PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
            if (passwordDialProgressiveController == null || passwordDialProgressiveController.isDeleteTraceExpanded$coui_support_passworddial_release()) {
                String str2 = passwordDialIconKeyView.getVisibility() != 0 ? "visibility" : passwordDialIconKeyView.getAlpha() <= 0.001f ? "alpha" : passwordDialIconKeyView.getDrawable() == null ? PresentationLockIconView.DRAWABLE_DEF_TYPE : (passwordDialIconKeyView.getImageAlpha() == 0 || ((drawable = passwordDialIconKeyView.getDrawable()) != null && drawable.getAlpha() == 0)) ? "icon" : (passwordDialIconKeyView.isEnabled() && passwordDialIconKeyView.isClickable()) ? PasswordDialDeleteTraceLog.INSTANCE.hasBlockingAncestor(passwordDialIconKeyView) ? "ancestor" : (passwordDialIconKeyView.isLaidOut() && (passwordDialIconKeyView.getWidth() == 0 || passwordDialIconKeyView.getHeight() == 0)) ? HLogConst.KEY_SIZE : null : "interaction";
                if (str2 == null) {
                    CollectionsKt__MutableCollectionsKt.removeAll(this.deleteTraceFaults, new Function1() { // from class: com.coui.appcompat.passworddial.COUIPasswordDial$checkDeleteTraceState$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Boolean invoke(String str3) {
                            return Boolean.valueOf(StringsKt__StringsJVMKt.startsWith(str3, "state:", false));
                        }
                    });
                } else {
                    traceDeleteFault("state:".concat(str2), str);
                }
            }
        }
    }

    public final void collapseImmediate() {
        cancelIdleAutoExpand();
        this.pendingShowExpandedImmediately = false;
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController != null) {
            passwordDialProgressiveController.pendingShowExpanded = false;
            passwordDialProgressiveController.pendingPlayEnter = false;
            if (passwordDialProgressiveController.layoutInitialized) {
                passwordDialProgressiveController.cancelVerticalRevealAnimation();
                passwordDialProgressiveController.releaseAllKeysTouchForPanelGesture();
                passwordDialProgressiveController.applyCollapsedStateImmediate();
            }
        }
    }

    public final String deleteTraceKeyState() {
        PasswordDialIconKeyView passwordDialIconKeyView = this.deleteKeyView;
        if (passwordDialIconKeyView == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder("v=");
        sb.append(passwordDialIconKeyView.getVisibility());
        sb.append(",a=");
        sb.append(passwordDialIconKeyView.getAlpha());
        sb.append(",ia=");
        sb.append(passwordDialIconKeyView.getImageAlpha());
        sb.append(",da=");
        Drawable drawable = passwordDialIconKeyView.getDrawable();
        sb.append(drawable != null ? Integer.valueOf(drawable.getAlpha()) : null);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ensureProgressiveController() {
        /*
            r15 = this;
            com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController r0 = r15.progressiveController
            if (r0 != 0) goto L51
            boolean r0 = r15.isAttachedToWindow()
            if (r0 != 0) goto Lb
            goto L51
        Lb:
            android.view.View r0 = r15.pendingGestureTouchHost
            if (r0 != 0) goto L11
            r6 = r15
            goto L12
        L11:
            r6 = r0
        L12:
            android.view.View r7 = r15.pendingGestureRevealPanel
            com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController r1 = new com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController
            com.coui.appcompat.passworddial.key.PasswordDialMatrixLayout r0 = r15.matrix
            r12 = 0
            if (r0 != 0) goto L1d
            r2 = r12
            goto L1e
        L1d:
            r2 = r0
        L1e:
            java.util.ArrayList<android.widget.TextView> r3 = r15.progressiveKeyViews
            com.coui.appcompat.passworddial.key.PasswordDialIconKeyView r4 = r15.deleteKeyView
            java.util.List<? extends android.view.View> r10 = r15.pendingFooterRevealTargets
            int r0 = r15.resolvedKeyRenderMode
            r13 = 0
            r14 = 1
            if (r0 != r14) goto L2c
            r11 = r14
            goto L2d
        L2c:
            r11 = r13
        L2d:
            r8 = 0
            r9 = 0
            r5 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r1.setOnChainRevealProgressListener$coui_support_passworddial_release(r12)
            r1.initCollapsed()
            boolean r15 = r5.pendingGestureDebugOverlay
            if (r15 != 0) goto L46
            com.coui.appcompat.passworddial.gesture.PasswordDialGestureLog r15 = com.coui.appcompat.passworddial.gesture.PasswordDialGestureLog.INSTANCE
            r15.getClass()
            boolean r15 = com.coui.appcompat.passworddial.gesture.PasswordDialGestureLog.paramsGestureDebugEnabled
            if (r15 == 0) goto L4f
        L46:
            com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController r15 = r5.progressiveController
            if (r15 == 0) goto L4d
            r15.setGestureDebugOverlayEnabled(r14)
        L4d:
            r5.pendingGestureDebugOverlay = r13
        L4f:
            r5.progressiveController = r1
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.COUIPasswordDial.ensureProgressiveController():void");
    }

    public final void finishDeleteKeyHideAnimation(PasswordDialIconKeyView passwordDialIconKeyView, long j, int i) {
        passwordDialIconKeyView.cancelTouchScaleSettledWait$coui_support_passworddial_release();
        passwordDialIconKeyView.finalizeDeleteKeyHiddenVisuals$coui_support_passworddial_release();
        passwordDialIconKeyView.setTouchDeformEnabled(false);
        applyDeleteKeyShownImmediate(passwordDialIconKeyView, false);
        setDeleteKeyVisibilityAnimating(false);
        notifyDeleteKeyChainActive(false);
        if (j == this.deleteTraceSeq && i == this.deleteTraceMount) {
            this.deleteTraceStage = "idle";
        }
        traceDeleteState$default(this, "RESULT", "source=hide origin=" + j + '/' + i, 4);
    }

    public final int getChainRevealOffsetYPx() {
        if (isAttachedToWindow()) {
            ensureProgressiveController();
        }
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController != null) {
            return passwordDialProgressiveController.getCurrentRevealOffsetY();
        }
        return 0;
    }

    public final float getChainRevealProgress() {
        if (isAttachedToWindow()) {
            ensureProgressiveController();
        }
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController != null) {
            return passwordDialProgressiveController.getChainRevealProgress();
        }
        return 0.0f;
    }

    public final int getChainRevealTravelYPx() {
        if (isAttachedToWindow()) {
            ensureProgressiveController();
        }
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController != null) {
            return passwordDialProgressiveController.getRevealTravelYPx();
        }
        return 0;
    }

    public final int getKeyRenderMode() {
        return this.keyRenderMode;
    }

    public final MediumFoldHorizontalAlignOffsets getMediumFoldHorizontalAlignOffsets() {
        return this.mediumFoldAlignOffsets;
    }

    public final int getMediumFoldHorizontalOffsetPx() {
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController != null) {
            return passwordDialProgressiveController.getCurrentMediumFoldOffsetX();
        }
        MediumFoldHorizontalAlignOffsets mediumFoldHorizontalAlignOffsets = this.mediumFoldAlignOffsets;
        if (mediumFoldHorizontalAlignOffsets != null) {
            return mediumFoldHorizontalAlignOffsets.resolveOffsetPx(this.currentMediumFoldAlign);
        }
        return 0;
    }

    public final void notifyDeleteKeyChainActive(boolean z) {
        if (this.progressiveController == null && isAttachedToWindow()) {
            ensureProgressiveController();
        }
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController != null) {
            passwordDialProgressiveController.setDeleteKeyChainActive(z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.deleteTraceMount++;
        this.deleteTraceFaults.clear();
        traceDeleteState$default(this, "ATTACH", null, 6);
        applyKeyRenderModeToKeys();
        if (this.progressiveController == null) {
            ensureProgressiveController();
        }
        if (this.pendingShowExpandedImmediately) {
            showExpandedImmediately();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        traceDeleteState$default(this, "DETACH", null, 6);
        cancelIdleAutoExpand();
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController != null) {
            passwordDialProgressiveController.release();
        }
        this.progressiveController = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i != 0) {
            releaseAllKeyTouchScalesForHostTransition();
        }
        checkDeleteTraceState$coui_support_passworddial_release("host_visibility");
        if (i == 0 && isShown() && !this.idleAutoExpandPosted) {
            this.idleAutoExpandPosted = true;
            COUIPasswordDial$$ExternalSyntheticLambda0 cOUIPasswordDial$$ExternalSyntheticLambda0 = new COUIPasswordDial$$ExternalSyntheticLambda0(0);
            cOUIPasswordDial$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            post(cOUIPasswordDial$$ExternalSyntheticLambda0);
        }
    }

    public final void playEnterAnimIfNeeded() {
        cancelIdleAutoExpand();
        if (isAttachedToWindow()) {
            ensureProgressiveController();
        }
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController != null) {
            passwordDialProgressiveController.resumeAfterHostDisappearIfNeeded();
            if (passwordDialProgressiveController.pendingShowExpanded) {
                PasswordDialGestureLog.INSTANCE.d("playEnterAnim ignored: pendingShowExpanded");
            } else if (passwordDialProgressiveController.layoutInitialized) {
                passwordDialProgressiveController.playEnterAnimInternal();
            } else {
                passwordDialProgressiveController.pendingPlayEnter = true;
            }
        }
    }

    public final void prepareForHostDisappear() {
        cancelIdleAutoExpand();
        this.pendingShowExpandedImmediately = false;
        releaseAllKeyTouchScalesForHostTransition();
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController != null) {
            passwordDialProgressiveController.freezeForHostDisappear();
        }
    }

    public final void releaseAllKeyTouchScalesForHostTransition() {
        ArrayList<TextView> arrayList = this.progressiveKeyViews;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TextView textView = arrayList.get(i);
            i++;
            TextView textView2 = textView;
            PasswordDialKeyView passwordDialKeyView = textView2 instanceof PasswordDialKeyView ? (PasswordDialKeyView) textView2 : null;
            if (passwordDialKeyView != null) {
                passwordDialKeyView.releaseTouchForPanelGesture$coui_support_passworddial_release();
            }
        }
        PasswordDialIconKeyView passwordDialIconKeyView = this.deleteKeyView;
        if (passwordDialIconKeyView != null) {
            passwordDialIconKeyView.releaseTouchForPanelGesture$coui_support_passworddial_release();
        }
    }

    public final int resolveMediumFoldOffsetPx(int i, MediumFoldHorizontalAlign mediumFoldHorizontalAlign) {
        if (i <= 0) {
            return 0;
        }
        MediumFoldHorizontalAlignOffsets mediumFoldHorizontalAlignOffsets = this.mediumFoldAlignOffsets;
        return mediumFoldHorizontalAlignOffsets != null ? mediumFoldHorizontalAlignOffsets.resolveOffsetPx(mediumFoldHorizontalAlign) : MediumFoldHorizontalAlign.Companion.resolveDefaultOffsetPx(i, mediumFoldHorizontalAlign);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (f < getAlpha() - 0.001f) {
            releaseAllKeyTouchScalesForHostTransition();
        }
        super.setAlpha(f);
    }

    public final void setDeleteKeyShown(boolean z, boolean z2) {
        PasswordDialIconKeyView passwordDialIconKeyView;
        if (this.deleteKeyShown == z) {
            if (z && (passwordDialIconKeyView = this.deleteKeyView) != null) {
                passwordDialIconKeyView.cancelArmHideOnNextRelease$coui_support_passworddial_release();
            }
            checkDeleteTraceState$coui_support_passworddial_release("repeat");
            return;
        }
        String str = this.deleteTraceStage;
        this.deleteTraceSeq++;
        this.deleteTraceFaults.clear();
        this.deleteKeyShown = z;
        this.deleteTraceStage = z ? "show" : "hide";
        PasswordDialIconKeyView passwordDialIconKeyView2 = this.deleteKeyView;
        if (passwordDialIconKeyView2 == null) {
            traceDeleteFault("missing_key", "request");
            return;
        }
        if (z2) {
            traceDeleteState$default(this, "CHANGE", "from=" + str, 4);
        }
        if (!z2) {
            String strDeleteTraceKeyState = deleteTraceKeyState();
            passwordDialIconKeyView2.cancelTouchScaleSettledWait$coui_support_passworddial_release();
            passwordDialIconKeyView2.cancelDeleteHideSettledWait$coui_support_passworddial_release();
            setDeleteKeyVisibilityAnimating(false);
            COUISpringAnimation cOUISpringAnimation = this.deleteAlphaSpring;
            if (cOUISpringAnimation != null) {
                cOUISpringAnimation.cancel();
            }
            syncDeleteAlphaHolder(passwordDialIconKeyView2);
            if (!z) {
                passwordDialIconKeyView2.finalizeDeleteKeyHiddenVisuals$coui_support_passworddial_release();
                passwordDialIconKeyView2.setTouchDeformEnabled(false);
            }
            applyDeleteKeyShownImmediate(passwordDialIconKeyView2, z);
            notifyDeleteKeyChainActive(z);
            this.deleteTraceStage = "idle";
            traceDeleteState$default(this, "RESULT", "immediate=true from=" + str + " before={" + strDeleteTraceKeyState + '}', 4);
            return;
        }
        if (this.deleteAlphaSpring == null) {
            PasswordDialDeleteKeyVisibilityParams passwordDialDeleteKeyVisibilityParams = PasswordDialDeleteKeyVisibilityParamsHolder.INSTANCE.get();
            SpringData alphaShowSpring = passwordDialDeleteKeyVisibilityParams.getAlphaShowSpring();
            COUISpringForce response = new COUISpringForce().setBounce(alphaShowSpring.getBounce()).setResponse(alphaShowSpring.getResponse());
            FloatValueHolder floatValueHolder = new FloatValueHolder(RangesKt___RangesKt.coerceIn(passwordDialIconKeyView2.getAlpha(), 0.0f, 1.0f));
            this.deleteAlphaHolder = floatValueHolder;
            COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(floatValueHolder);
            cOUISpringAnimation2.setMinimumVisibleChange(passwordDialDeleteKeyVisibilityParams.getAlphaMinVisibleChange());
            cOUISpringAnimation2.setSpring(response);
            COUIPasswordDial$$ExternalSyntheticLambda1 cOUIPasswordDial$$ExternalSyntheticLambda1 = new COUIPasswordDial$$ExternalSyntheticLambda1();
            cOUIPasswordDial$$ExternalSyntheticLambda1.f$0 = passwordDialIconKeyView2;
            VarHandle.storeStoreFence();
            cOUISpringAnimation2.addUpdateListener(cOUIPasswordDial$$ExternalSyntheticLambda1);
            COUIPasswordDial$$ExternalSyntheticLambda2 cOUIPasswordDial$$ExternalSyntheticLambda2 = new COUIPasswordDial$$ExternalSyntheticLambda2();
            cOUIPasswordDial$$ExternalSyntheticLambda2.f$0 = this;
            cOUIPasswordDial$$ExternalSyntheticLambda2.f$1 = passwordDialIconKeyView2;
            VarHandle.storeStoreFence();
            cOUISpringAnimation2.addEndListener(cOUIPasswordDial$$ExternalSyntheticLambda2);
            this.deleteAlphaSpring = cOUISpringAnimation2;
        }
        if (!z) {
            passwordDialIconKeyView2.beginDeleteKeyHideVisuals$coui_support_passworddial_release();
            setDeleteKeyVisibilityAnimating(true);
            passwordDialIconKeyView2.setClickable(false);
            passwordDialIconKeyView2.forceReleaseTouchForHide$coui_support_passworddial_release();
            long j = this.deleteTraceSeq;
            int i = this.deleteTraceMount;
            this.deleteTraceStage = "posted";
            COUIPasswordDial$$ExternalSyntheticLambda3 cOUIPasswordDial$$ExternalSyntheticLambda3 = new COUIPasswordDial$$ExternalSyntheticLambda3();
            cOUIPasswordDial$$ExternalSyntheticLambda3.f$0 = this;
            cOUIPasswordDial$$ExternalSyntheticLambda3.f$1 = passwordDialIconKeyView2;
            cOUIPasswordDial$$ExternalSyntheticLambda3.f$2 = j;
            cOUIPasswordDial$$ExternalSyntheticLambda3.f$3 = i;
            VarHandle.storeStoreFence();
            passwordDialIconKeyView2.post(cOUIPasswordDial$$ExternalSyntheticLambda3);
            return;
        }
        passwordDialIconKeyView2.cancelTouchScaleSettledWait$coui_support_passworddial_release();
        passwordDialIconKeyView2.cancelDeleteHideSettledWait$coui_support_passworddial_release();
        passwordDialIconKeyView2.restoreDeleteKeyIconVisualsForShow$coui_support_passworddial_release();
        passwordDialIconKeyView2.setVisibility(0);
        passwordDialIconKeyView2.setEnabled(true);
        passwordDialIconKeyView2.setClickable(true);
        passwordDialIconKeyView2.setTouchDeformEnabled(true);
        passwordDialIconKeyView2.setImportantForAccessibility(1);
        passwordDialIconKeyView2.setAlpha(0.0f);
        setDeleteKeyVisibilityAnimating(true);
        notifyDeleteKeyChainActive(true);
        PasswordDialDeleteKeyVisibilityParams passwordDialDeleteKeyVisibilityParams2 = PasswordDialDeleteKeyVisibilityParamsHolder.INSTANCE.get();
        COUISpringAnimation cOUISpringAnimation3 = this.deleteAlphaSpring;
        if (cOUISpringAnimation3 != null) {
        }
        COUISpringAnimation cOUISpringAnimation4 = this.deleteAlphaSpring;
        COUISpringForce spring = cOUISpringAnimation4 != null ? cOUISpringAnimation4.getSpring() : null;
        if (spring != null) {
            spring.setBounce(passwordDialDeleteKeyVisibilityParams2.getAlphaShowSpring().getBounce());
            spring.setResponse(passwordDialDeleteKeyVisibilityParams2.getAlphaShowSpring().getResponse());
        }
        syncDeleteAlphaHolder(passwordDialIconKeyView2);
        this.deleteShowTraceSeq = this.deleteTraceSeq;
        this.deleteShowTraceMount = this.deleteTraceMount;
        COUISpringAnimation cOUISpringAnimation5 = this.deleteAlphaSpring;
        if (cOUISpringAnimation5 != null) {
            cOUISpringAnimation5.animateToFinalPosition(1.0f);
        }
    }

    public final void setDeleteStyle(Drawable drawable) {
        Drawable drawableMutate = drawable.mutate();
        int i = this.keyboardNumberTextColor;
        if (i != 0) {
            drawableMutate.setTint(i);
        }
        PasswordDialSideStyle passwordDialSideStyleBuild = new PasswordDialSideStyle.Builder().drawable(drawableMutate).description(getContext().getString(R.string.coui_number_keyboard_delete)).type(1).build();
        this.mDeleteStyle = passwordDialSideStyleBuild;
        PasswordDialIconKeyView passwordDialIconKeyView = this.deleteKeyView;
        if (passwordDialIconKeyView != null && passwordDialSideStyleBuild != null) {
            Drawable drawable2 = passwordDialSideStyleBuild.getDrawable();
            if (drawable2 != null) {
                passwordDialIconKeyView.setImageDrawable(drawable2);
            }
            CharSequence description = passwordDialSideStyleBuild.getDescription();
            if (description != null) {
                passwordDialIconKeyView.setContentDescription(description);
            }
        }
        applyDeleteTint();
    }

    public final void setGestureDebugOverlayEnabled(boolean z) {
        Unit unit;
        this.pendingGestureDebugOverlay = z;
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController != null) {
            passwordDialProgressiveController.setGestureDebugOverlayEnabled(z);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit != null || z) {
            return;
        }
        this.pendingGestureDebugOverlay = false;
    }

    public final void setKeyRenderMode(int i) {
        if (i != 0 && i != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unsupported key render mode: "));
        } else {
            if (this.keyRenderMode == i) {
                return;
            }
            this.keyRenderMode = i;
            applyKeyRenderModeToKeys();
        }
    }

    public final void setKeyShaderBlendColor(int i) {
        if (this.resolvedKeyRenderMode == 1) {
            return;
        }
        Integer num = this.keyShaderBlendColor;
        if (num != null && num.intValue() == i) {
            return;
        }
        Integer numValueOf = Integer.valueOf(i);
        this.keyShaderBlendColor = numValueOf;
        if (this.resolvedKeyRenderMode == 1) {
            return;
        }
        int iIntValue = numValueOf.intValue();
        PasswordDialMatrixLayout passwordDialMatrixLayout = this.matrix;
        if (passwordDialMatrixLayout == null) {
            passwordDialMatrixLayout = null;
        }
        int childCount = passwordDialMatrixLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            PasswordDialMatrixLayout passwordDialMatrixLayout2 = this.matrix;
            if (passwordDialMatrixLayout2 == null) {
                passwordDialMatrixLayout2 = null;
            }
            View childAt = passwordDialMatrixLayout2.getChildAt(i2);
            if (childAt instanceof PasswordDialKeyView) {
                ((PasswordDialKeyView) childAt).setShaderBlendColor$coui_support_passworddial_release(iIntValue);
            } else if (childAt instanceof PasswordDialIconKeyView) {
                ((PasswordDialIconKeyView) childAt).setShaderBlendColor$coui_support_passworddial_release(iIntValue);
            }
        }
    }

    public final void setKeyboardNumberTextColor(int i) {
        this.keyboardNumberTextColor = i;
        applyNumberTextColor();
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) throws Resources.NotFoundException {
        int dimensionPixelSize;
        if (layoutParams == null) {
            layoutParams = null;
        } else {
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.coui_password_dial_grid_padding_horizontal);
            if (dimensionPixelSize2 > 0 && layoutParams.width == (dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.coui_numeric_keyboard_view_width))) {
                layoutParams.width = (dimensionPixelSize2 * 2) + dimensionPixelSize;
            }
        }
        super.setLayoutParams(layoutParams);
    }

    public final void setLeftStyle(PasswordDialSideStyle passwordDialSideStyle) {
    }

    public final void setMediumFoldHorizontalAlign(MediumFoldHorizontalAlign mediumFoldHorizontalAlign, int i, boolean z, Function0 function0) {
        applyMediumFoldHorizontalOffset(mediumFoldHorizontalAlign, resolveMediumFoldOffsetPx(i, mediumFoldHorizontalAlign), z, function0);
    }

    public final void setMediumFoldHorizontalAlignOffsets(MediumFoldHorizontalAlignOffsets mediumFoldHorizontalAlignOffsets) {
        this.mediumFoldAlignOffsets = mediumFoldHorizontalAlignOffsets;
    }

    public final void setMediumFoldHorizontalOffsetPx(int i, boolean z, Function0 function0) {
        Object obj;
        MediumFoldHorizontalAlign mediumFoldHorizontalAlign;
        int width = getWidth();
        if (width <= 0) {
            mediumFoldHorizontalAlign = i < 0 ? MediumFoldHorizontalAlign.LEFT : i > 0 ? MediumFoldHorizontalAlign.RIGHT : MediumFoldHorizontalAlign.CENTER;
        } else {
            MediumFoldHorizontalAlign mediumFoldHorizontalAlign2 = MediumFoldHorizontalAlign.LEFT;
            int iResolveMediumFoldOffsetPx = resolveMediumFoldOffsetPx(width, mediumFoldHorizontalAlign2);
            MediumFoldHorizontalAlign mediumFoldHorizontalAlign3 = MediumFoldHorizontalAlign.CENTER;
            int iResolveMediumFoldOffsetPx2 = resolveMediumFoldOffsetPx(width, mediumFoldHorizontalAlign3);
            MediumFoldHorizontalAlign mediumFoldHorizontalAlign4 = MediumFoldHorizontalAlign.RIGHT;
            Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(mediumFoldHorizontalAlign2, Integer.valueOf(Math.abs(i - iResolveMediumFoldOffsetPx))), TuplesKt.to(mediumFoldHorizontalAlign3, Integer.valueOf(Math.abs(i - iResolveMediumFoldOffsetPx2))), TuplesKt.to(mediumFoldHorizontalAlign4, Integer.valueOf(Math.abs(i - resolveMediumFoldOffsetPx(width, mediumFoldHorizontalAlign4))))}).iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    int iIntValue = ((Number) ((Pair) next).getSecond()).intValue();
                    do {
                        Object next2 = it.next();
                        int iIntValue2 = ((Number) ((Pair) next2).getSecond()).intValue();
                        if (iIntValue > iIntValue2) {
                            next = next2;
                            iIntValue = iIntValue2;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            Pair pair = (Pair) obj;
            if (pair == null || (mediumFoldHorizontalAlign = (MediumFoldHorizontalAlign) pair.getFirst()) == null) {
                mediumFoldHorizontalAlign = MediumFoldHorizontalAlign.CENTER;
            }
        }
        applyMediumFoldHorizontalOffset(mediumFoldHorizontalAlign, i, z, function0);
    }

    public final void setNumberBackgroundColor(int i) {
        this.numberBackgroundColor = i;
        applyKeyRenderModeToKeys();
    }

    public final void setOnChainRevealProgressListener(PasswordDialChainRevealListener passwordDialChainRevealListener) {
        if (isAttachedToWindow()) {
            ensureProgressiveController();
        }
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController != null) {
            passwordDialProgressiveController.setOnChainRevealProgressListener$coui_support_passworddial_release(passwordDialChainRevealListener);
        }
    }

    public final void setOnClickItemListener(PasswordDialOnClickItemListener passwordDialOnClickItemListener) {
        this.clickListener = passwordDialOnClickItemListener;
    }

    public final void setRightStyle(PasswordDialSideStyle passwordDialSideStyle, boolean z) {
        if (passwordDialSideStyle == null) {
            setDeleteKeyShown(false, z);
            return;
        }
        this.mDeleteStyle = passwordDialSideStyle;
        PasswordDialIconKeyView passwordDialIconKeyView = this.deleteKeyView;
        if (passwordDialIconKeyView != null) {
            Drawable drawable = passwordDialSideStyle.getDrawable();
            if (drawable != null) {
                passwordDialIconKeyView.setImageDrawable(drawable);
            }
            CharSequence description = passwordDialSideStyle.getDescription();
            if (description != null) {
                passwordDialIconKeyView.setContentDescription(description);
            }
        }
        applyDeleteTint();
        setDeleteKeyShown(true, z);
    }

    public final void setSideBackgroundColor(int i) {
        this.sideBackgroundColor = i;
        applyKeyRenderModeToKeys();
    }

    public final void showExpandedImmediately() {
        cancelIdleAutoExpand();
        if (!isAttachedToWindow()) {
            this.pendingShowExpandedImmediately = true;
            return;
        }
        ensureProgressiveController();
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        if (passwordDialProgressiveController == null) {
            this.pendingShowExpandedImmediately = true;
            return;
        }
        this.pendingShowExpandedImmediately = false;
        passwordDialProgressiveController.resumeAfterHostDisappearIfNeeded();
        passwordDialProgressiveController.pendingPlayEnter = false;
        if (passwordDialProgressiveController.layoutInitialized) {
            passwordDialProgressiveController.showExpandedImmediatelyInternal();
        } else {
            passwordDialProgressiveController.pendingShowExpanded = true;
            PasswordDialGestureLog.INSTANCE.d("showExpandedImmediately pending layout");
        }
    }

    public final void syncDeleteAlphaHolder(PasswordDialIconKeyView passwordDialIconKeyView) {
        FloatValueHolder floatValueHolder = this.deleteAlphaHolder;
        if (floatValueHolder == null) {
            return;
        }
        floatValueHolder.setValue(RangesKt___RangesKt.coerceIn(passwordDialIconKeyView.getAlpha(), 0.0f, 1.0f));
    }

    public final void traceDeleteFault(String str, String str2) {
        if (this.deleteTraceFaults.add(str)) {
            traceDeleteState("FAULT", CursorUtil$$ExternalSyntheticOutline0.m("reason=", str, " source=", str2), true);
        }
    }

    public final void traceDeleteHideStep(int i, String str, long j) {
        if (j == this.deleteTraceSeq && i == this.deleteTraceMount && isAttachedToWindow()) {
            return;
        }
        traceDeleteFault("stale:" + j + '/' + i, "hide_".concat(str));
    }

    public final void traceDeleteState(String str, String str2, boolean z) {
        String str3;
        String strKeyState = z ? PasswordDialDeleteTraceLog.INSTANCE.keyState(this.deleteKeyView) : deleteTraceKeyState();
        PasswordDialDeleteTraceLog passwordDialDeleteTraceLog = PasswordDialDeleteTraceLog.INSTANCE;
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, " id=");
        sbM16m.append(Integer.toHexString(System.identityHashCode(this)));
        sbM16m.append(" mount=");
        sbM16m.append(this.deleteTraceMount);
        sbM16m.append(" seq=");
        sbM16m.append(this.deleteTraceSeq);
        sbM16m.append(" target=");
        sbM16m.append(this.deleteKeyShown);
        sbM16m.append(" running=");
        sbM16m.append(this.deleteKeyVisibilityAnimating);
        sbM16m.append(" stage=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM16m, this.deleteTraceStage, " key={", strKeyState, "} host=");
        sbM16m.append(getVisibility());
        sbM16m.append('/');
        sbM16m.append(getAlpha());
        sbM16m.append('/');
        sbM16m.append(getWindowVisibility());
        sbM16m.append('/');
        sbM16m.append(isAttachedToWindow());
        sbM16m.append('/');
        sbM16m.append(isShown());
        sbM16m.append(" chain=");
        PasswordDialProgressiveController passwordDialProgressiveController = this.progressiveController;
        sbM16m.append(passwordDialProgressiveController != null ? passwordDialProgressiveController.deleteTraceChainState$coui_support_passworddial_release() : null);
        sbM16m.append(' ');
        sbM16m.append(str2);
        if (z) {
            str3 = " " + passwordDialDeleteTraceLog.hostState(this);
        } else {
            str3 = "";
        }
        sbM16m.append(str3);
        passwordDialDeleteTraceLog.i(sbM16m.toString());
    }

    public final void setRightStyle(PasswordDialSideStyle passwordDialSideStyle) {
        setRightStyle(passwordDialSideStyle, false);
    }

    public final void bindUnlockGesture(View view, View view2, View view3) {
        bindUnlockGesture(view, view2, CollectionsKt__CollectionsKt.listOfNotNull(view3));
    }

    public final void bindUnlockGesture(View view, View view2) {
        bindUnlockGesture(view, view2, (View) null);
    }

    @Deprecated
    public final void bindUnlockGesture(View view) {
        bindUnlockGesture(view, view);
    }

    public COUIPasswordDial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public COUIPasswordDial(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public /* synthetic */ COUIPasswordDial(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? R.style.Widget_COUI_COUIPasswordDial : i2);
    }

    public COUIPasswordDial(Context context) {
        this(context, null, 0, 0, 14, null);
    }
}
