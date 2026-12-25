package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import android.util.ArrayMap;
import android.util.Property;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.qs.QSBrightness;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.oplus.systemui.plugins.qs.OplusSeparateQSPluginImpl;
import com.oplus.systemui.plugins.qs.util.AnimatableProperty;
import com.oplus.systemui.plugins.qs.util.AnimationProperties;
import com.oplus.systemui.plugins.qs.widget.OneHandedEnableProvider;
import com.oplus.systemui.plugins.qs.widget.OplusQsToggleSliderLayout;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class EditableBrightnessViewHolder {
    public static final Companion Companion = new Companion();
    private static final PathInterpolator PANEL_TRANSITION_INTERPOLATOR = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    private static final String TAG = "EditableBrightnessViewHolder";
    private Function0 endAction;
    public boolean isBeingDragged;
    public boolean isEditMode;
    public boolean isListening;
    private final View.OnAttachStateChangeListener onAttachStateListener;
    private final AnimatableProperty panelAlphaAnimator;
    public final AnimationProperties panelAlphaInPropertiesAnimation;
    public final AnimationProperties panelAlphaOutPropertiesAnimator;
    private final Lazy qsBrightness$delegate;
    private final EditableBrightnessViewHolder$showMirrorListener$1 showMirrorListener;
    private final View.OnClickListener sliderClickListener;
    private final View.OnLongClickListener sliderLongClickListener;
    private OplusQsToggleSliderLayout toggleSliderLayout;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.viewholder.EditableBrightnessViewHolder$initSliderLayout$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements OneHandedEnableProvider {
        @Override // com.oplus.systemui.plugins.qs.widget.OneHandedEnableProvider
        public boolean getOneHandedEnable() {
            OplusSeparateQSPlugin.IStub proxy = OplusSeparateQSPluginImpl.Companion.getProxy();
            if (proxy != null) {
                return proxy.getOneHandedEnable();
            }
            return false;
        }
    }

    public static QSBrightness $r8$lambda$keyddgpJehqVRjJ9pr16dD5XFIE(EditableBrightnessViewHolder editableBrightnessViewHolder) {
        QSBrightness qSBrightnessBindQSBrightness;
        OplusQsToggleSliderLayout oplusQsToggleSliderLayout = editableBrightnessViewHolder.toggleSliderLayout;
        if (oplusQsToggleSliderLayout == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("cannot get toggleSliderLayout");
            return null;
        }
        OplusSeparateQSPlugin.IStub proxy = OplusSeparateQSPluginImpl.Companion.getProxy();
        if (proxy != null && (qSBrightnessBindQSBrightness = proxy.bindQSBrightness(oplusQsToggleSliderLayout, editableBrightnessViewHolder.sliderClickListener, editableBrightnessViewHolder.sliderLongClickListener)) != null) {
            return qSBrightnessBindQSBrightness;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("cannot get QSVolume from host");
        return null;
    }

    public EditableBrightnessViewHolder() {
        EditableBrightnessViewHolder$sliderClickListener$1 editableBrightnessViewHolder$sliderClickListener$1 = new EditableBrightnessViewHolder$sliderClickListener$1();
        editableBrightnessViewHolder$sliderClickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sliderClickListener = editableBrightnessViewHolder$sliderClickListener$1;
        EditableBrightnessViewHolder$sliderLongClickListener$1 editableBrightnessViewHolder$sliderLongClickListener$1 = new EditableBrightnessViewHolder$sliderLongClickListener$1();
        editableBrightnessViewHolder$sliderLongClickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sliderLongClickListener = editableBrightnessViewHolder$sliderLongClickListener$1;
        EditableBrightnessViewHolder$$ExternalSyntheticLambda0 editableBrightnessViewHolder$$ExternalSyntheticLambda0 = new EditableBrightnessViewHolder$$ExternalSyntheticLambda0();
        editableBrightnessViewHolder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.qsBrightness$delegate = LazyKt__LazyJVMKt.lazy(editableBrightnessViewHolder$$ExternalSyntheticLambda0);
        AnimatableProperty animatablePropertyFrom = AnimatableProperty.Companion.from("qsPanelAlpha", EditableBrightnessViewHolder$panelAlphaAnimator$1.INSTANCE, EditableBrightnessViewHolder$panelAlphaAnimator$2.INSTANCE, R.id.qs_alpha_animator_tag, R.id.qs_alpha_animator_start_tag, R.id.qs_alpha_animator_end_tag);
        this.panelAlphaAnimator = animatablePropertyFrom;
        AnimationProperties duration = new AnimationProperties().setDuration(300L);
        Property<View, Float> property = animatablePropertyFrom.getProperty();
        PathInterpolator pathInterpolator = PANEL_TRANSITION_INTERPOLATOR;
        if (duration.mInterpolatorMap == null) {
            duration.mInterpolatorMap = new ArrayMap();
        }
        duration.mInterpolatorMap.put(property, pathInterpolator);
        this.panelAlphaOutPropertiesAnimator = duration;
        AnimationProperties duration2 = new AnimationProperties().setDuration(300L);
        Property<View, Float> property2 = animatablePropertyFrom.getProperty();
        if (duration2.mInterpolatorMap == null) {
            duration2.mInterpolatorMap = new ArrayMap();
        }
        duration2.mInterpolatorMap.put(property2, pathInterpolator);
        EditableBrightnessViewHolder$panelAlphaInPropertiesAnimation$1 editableBrightnessViewHolder$panelAlphaInPropertiesAnimation$1 = new EditableBrightnessViewHolder$panelAlphaInPropertiesAnimation$1();
        editableBrightnessViewHolder$panelAlphaInPropertiesAnimation$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.panelAlphaInPropertiesAnimation = duration2.setAnimationEndAction(editableBrightnessViewHolder$panelAlphaInPropertiesAnimation$1);
        EditableBrightnessViewHolder$showMirrorListener$1 editableBrightnessViewHolder$showMirrorListener$1 = new EditableBrightnessViewHolder$showMirrorListener$1();
        editableBrightnessViewHolder$showMirrorListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.showMirrorListener = editableBrightnessViewHolder$showMirrorListener$1;
        EditableBrightnessViewHolder$onAttachStateListener$1 editableBrightnessViewHolder$onAttachStateListener$1 = new EditableBrightnessViewHolder$onAttachStateListener$1();
        editableBrightnessViewHolder$onAttachStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onAttachStateListener = editableBrightnessViewHolder$onAttachStateListener$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x000b, code lost:
    
        r2 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.oplus.systemui.plugins.qs.OplusQSRootView access$findQSRootView(com.oplus.systemui.plugins.qs.customize.view.viewholder.EditableBrightnessViewHolder r2) {
        /*
            com.oplus.systemui.plugins.qs.widget.OplusQsToggleSliderLayout r2 = r2.toggleSliderLayout
            r0 = 0
            if (r2 == 0) goto La
            android.view.ViewParent r2 = r2.getParent()
            goto Lb
        La:
            r2 = r0
        Lb:
            if (r2 == 0) goto L20
            boolean r1 = r2 instanceof com.oplus.systemui.plugins.qs.OplusQSRootView
            if (r1 != 0) goto L20
            boolean r1 = r2 instanceof android.view.View
            if (r1 == 0) goto L18
            android.view.View r2 = (android.view.View) r2
            goto L19
        L18:
            r2 = r0
        L19:
            if (r2 == 0) goto La
            android.view.ViewParent r2 = r2.getParent()
            goto Lb
        L20:
            com.oplus.systemui.plugins.qs.OplusQSRootView r2 = (com.oplus.systemui.plugins.qs.OplusQSRootView) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.view.viewholder.EditableBrightnessViewHolder.access$findQSRootView(com.oplus.systemui.plugins.qs.customize.view.viewholder.EditableBrightnessViewHolder):com.oplus.systemui.plugins.qs.OplusQSRootView");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QSBrightness getQsBrightness() {
        return (QSBrightness) this.qsBrightness$delegate.getValue();
    }

    public final void initSliderLayout(OplusQsToggleSliderLayout oplusQsToggleSliderLayout) {
        this.toggleSliderLayout = oplusQsToggleSliderLayout;
        if (oplusQsToggleSliderLayout != null) {
            oplusQsToggleSliderLayout.setOneHandedEnableProvider(new AnonymousClass1());
        }
    }

    public final void onViewCreated() {
        OplusQsToggleSliderLayout oplusQsToggleSliderLayout = this.toggleSliderLayout;
        if (oplusQsToggleSliderLayout != null) {
            oplusQsToggleSliderLayout.addOnAttachStateChangeListener(this.onAttachStateListener);
        }
        getQsBrightness().doInit();
    }

    public final void setBeingDragged(boolean z) {
        if (this.isBeingDragged != z) {
            this.isBeingDragged = z;
            getQsBrightness().updateSliderColor(z);
        }
    }

    public final void setEditMode(boolean z) {
        if (this.isEditMode != z) {
            this.isEditMode = z;
            getQsBrightness().setIsEditable(z);
        }
    }

    public final void setListening(boolean z) {
        if (this.isListening != z) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("[isListening] ", z), null, 8);
            this.isListening = z;
            getQsBrightness().setListening(z);
            if (!z) {
                getQsBrightness().unregisterCallbacks();
                return;
            }
            getQsBrightness().checkRestrictionAndSetEnabled();
            getQsBrightness().registerCallbacks();
            getQsBrightness().setShowMirrorListener(this.showMirrorListener);
        }
    }

    public final void updateColor(QSSpecialModeUpdateMonitor.ColorType colorType) {
        getQsBrightness().updateColor(colorType);
    }
}
