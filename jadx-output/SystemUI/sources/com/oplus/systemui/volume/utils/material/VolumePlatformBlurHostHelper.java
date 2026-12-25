package com.oplus.systemui.volume.utils.material;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import com.android.systemui.R;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplus.systemui.volume.repository.VolumeThemeRepository;
import com.oplus.systemui.volume.utils.material.VolumeBgBlurRuntime;
import com.oplus.systemui.volume.utils.material.VolumeMaterialCapability;
import com.oplus.systemui.volume.view.OplusVolumeDialogView$initODICaptionsH$1;
import com.oplus.systemui.volume.view.OplusVolumeRow;
import com.oplus.systemui.volume.view.OplusVolumeSettingsButton;
import com.oplus.systemui.volume.view.OplusVolumeSideAccessoryButton;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumePlatformBlurHostHelper {
    private final VolumeBgBlurHost host;
    private Function0 oliveRefreshAction;
    private Drawable panelBackground;
    private Runnable pendingSideAccessoryBlurRefresh;
    private View pendingSideAccessoryBlurRefreshRoot;
    private final VolumeThemeRepository themeRepo;
    private final HashMap<Integer, Drawable> barBackgroundMap = new HashMap<>();
    private final IdentityHashMap<View, View.OnLayoutChangeListener> pendingLayoutListeners = new IdentityHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.utils.material.VolumePlatformBlurHostHelper$assignSettingsButtonBackground$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements View.OnLayoutChangeListener {
        public /* synthetic */ VolumePlatformBlurHostHelper this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (view.getWidth() <= 0 || view.getHeight() <= 0) {
                return;
            }
            this.this$0.clearLayoutChangeListener(view);
            VolumeBgBlurRuntime.Companion.getClass();
            if (VolumeBgBlurRuntime.Companion.isInstalledLeaseActive()) {
                VolumeBlurManager.applySettingsButtonMixColors(view);
                OplusVolumeSettingsButton oplusVolumeSettingsButton = view instanceof OplusVolumeSettingsButton ? (OplusVolumeSettingsButton) view : null;
                if (oplusVolumeSettingsButton != null) {
                    oplusVolumeSettingsButton.refreshIconTintForPlatformBlur();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.utils.material.VolumePlatformBlurHostHelper$scheduleSideAccessoryBlurCaptureRefresh$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC23031 implements Runnable {
        public /* synthetic */ Ref$ObjectRef $refresh;
        public /* synthetic */ View $root;
        public /* synthetic */ VolumePlatformBlurHostHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Runnable runnable = this.this$0.pendingSideAccessoryBlurRefresh;
            T t = this.$refresh.element;
            if (runnable != (t == 0 ? null : (Runnable) t)) {
                return;
            }
            this.this$0.pendingSideAccessoryBlurRefresh = null;
            this.this$0.pendingSideAccessoryBlurRefreshRoot = null;
            VolumeBgBlurRuntime.Companion.getClass();
            if (VolumeBgBlurRuntime.Companion.isInstalledLeaseActive() && this.$root.isAttachedToWindow()) {
                List listSideAccessoryHosts = ((OplusVolumeDialogView$initODICaptionsH$1) this.this$0.host).sideAccessoryHosts();
                VolumePlatformBlurHostHelper volumePlatformBlurHostHelper = this.this$0;
                View view = this.$root;
                Iterator it = listSideAccessoryHosts.iterator();
                while (it.hasNext()) {
                    volumePlatformBlurHostHelper.bindSideAccessoryPlatformBlur(view, (View) it.next());
                }
            }
        }
    }

    public static Unit $r8$lambda$1GUwndmnjnGl0eThfzgMFkC0XHc(VolumePlatformBlurHostHelper volumePlatformBlurHostHelper) {
        ViewGroup viewGroup = ((OplusVolumeDialogView$initODICaptionsH$1) volumePlatformBlurHostHelper.host).this$0.mDialogView;
        if (viewGroup != null) {
            VolumePlatformBlurHostHelper$sam$java_lang_Runnable$0 volumePlatformBlurHostHelper$sam$java_lang_Runnable$0 = new VolumePlatformBlurHostHelper$sam$java_lang_Runnable$0();
            volumePlatformBlurHostHelper$sam$java_lang_Runnable$0.function = volumePlatformBlurHostHelper;
            VarHandle.storeStoreFence();
            viewGroup.post(volumePlatformBlurHostHelper$sam$java_lang_Runnable$0);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$Ki2Ussdxqm9IbCneOjwqRr-HKLs, reason: not valid java name */
    public static Unit m10613$r8$lambda$Ki2Ussdxqm9IbCneOjwqRrHKLs(OplusVolumeSettingsButton oplusVolumeSettingsButton, VolumePlatformBlurHostHelper volumePlatformBlurHostHelper, View view) {
        if (oplusVolumeSettingsButton.isAttachedToWindow()) {
            boolean z = oplusVolumeSettingsButton.getBackground() == null || !volumePlatformBlurHostHelper.isKeepablePlatformBackground(oplusVolumeSettingsButton.getBackground());
            if (z) {
                oplusVolumeSettingsButton.setBackground(VolumeBlurManager.INSTANCE.getVolumeSettingsButtonBackground(volumePlatformBlurHostHelper.getContext(), view, oplusVolumeSettingsButton, ((OplusVolumeDialogView$initODICaptionsH$1) volumePlatformBlurHostHelper.host).this$0.getMIsDefaultVolumeTheme()));
            }
            if (z || !VolumeBlurManager.hasPlatformBlurScreenshot(oplusVolumeSettingsButton.getBackground())) {
                VolumeBlurManager.applySettingsButtonMixColors(oplusVolumeSettingsButton);
            }
            oplusVolumeSettingsButton.refreshIconTintForPlatformBlur();
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$vV2Qh1fYkKWRPf2wRbboAqd4GAg(VolumeMaterialCapability volumeMaterialCapability, View view, VolumePlatformBlurHostHelper volumePlatformBlurHostHelper, View view2) {
        if (!volumeMaterialCapability.getUsesPlatformPaint() || view.isAttachedToWindow()) {
            if (volumeMaterialCapability.getPaintBackend() == VolumeMaterialCapability.PaintBackend.THEME_RES) {
                view.setBackground(volumePlatformBlurHostHelper.themeRepo.getAccessoryButtonThemeDrawable());
                view.setClipToOutline(false);
                view.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            } else if (volumeMaterialCapability.getUsesPlatformPaint()) {
                volumePlatformBlurHostHelper.bindSideAccessoryPlatformBlur(view2, view);
            } else {
                view.setBackground(VolumeBlurManager.INSTANCE.getVolumeSideAccessoryBackground(volumePlatformBlurHostHelper.getContext(), view2, view, ((OplusVolumeDialogView$initODICaptionsH$1) volumePlatformBlurHostHelper.host).this$0.getMIsDefaultVolumeTheme()));
                VolumeBlurManager.syncSideAccessoryElevationAndOutline(view, volumePlatformBlurHostHelper.themeRepo.isDefaultTheme(), volumePlatformBlurHostHelper.getContext().getResources().getDimension(R.dimen.volume_vertical_button_radius));
            }
        }
        return Unit.INSTANCE;
    }

    public VolumePlatformBlurHostHelper(VolumeBgBlurHost volumeBgBlurHost, VolumeThemeRepository volumeThemeRepository) {
        this.host = volumeBgBlurHost;
        this.themeRepo = volumeThemeRepository;
    }

    public static final boolean access$isSideAccessoryReadyForPlatformBlur(VolumePlatformBlurHostHelper volumePlatformBlurHostHelper, View view) {
        return ((OplusVolumeDialogView$initODICaptionsH$1) volumePlatformBlurHostHelper.host).this$0.isSliderShowing() && view.isAttachedToWindow() && view.getVisibility() == 0 && view.getWidth() > 0 && view.getHeight() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() {
        return ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.getContext();
    }

    public final void applyBarPanelBottomProgress(float f) {
        if (VolumeBlurManager.isVolumePlatformBlurEnabled(getContext())) {
            VolumeBlurManager.setVolumeBarPanelBottomAmount(f);
            Iterator it = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).volumeRows().iterator();
            while (it.hasNext()) {
                OplusVolumeSeekBar slider = ((OplusVolumeRow) it.next()).getSlider();
                if (slider != null) {
                    VolumeBlurManager.applyVolumeBarPanelBottomAmount(slider, f, false);
                }
            }
            Iterator it2 = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).sideAccessoryHosts().iterator();
            while (it2.hasNext()) {
                VolumeBlurManager.applyVolumeBarPanelBottomAmount((View) it2.next(), f, false);
            }
            OplusVolumeSettingsButton oplusVolumeSettingsButton = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mSettingsButton;
            if (oplusVolumeSettingsButton != null) {
                VolumeBlurManager.applySettingsButtonMixColors(oplusVolumeSettingsButton);
            }
        }
    }

    public final void assignSettingsButtonBackground(View view, boolean z) {
        OplusVolumeSettingsButton oplusVolumeSettingsButton = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mSettingsButton;
        if (oplusVolumeSettingsButton == null) {
            return;
        }
        if (!VolumeBlurManager.isVolumePlatformBlurEnabled(getContext())) {
            clearLayoutChangeListener(oplusVolumeSettingsButton);
            oplusVolumeSettingsButton.setBackground(null);
            return;
        }
        VolumePlatformBlurHostHelper$$ExternalSyntheticLambda0 volumePlatformBlurHostHelper$$ExternalSyntheticLambda0 = new VolumePlatformBlurHostHelper$$ExternalSyntheticLambda0();
        volumePlatformBlurHostHelper$$ExternalSyntheticLambda0.f$0 = oplusVolumeSettingsButton;
        volumePlatformBlurHostHelper$$ExternalSyntheticLambda0.f$1 = this;
        volumePlatformBlurHostHelper$$ExternalSyntheticLambda0.f$2 = view;
        VarHandle.storeStoreFence();
        if (view.isAttachedToWindow()) {
            volumePlatformBlurHostHelper$$ExternalSyntheticLambda0.invoke();
        } else {
            view.post(new VolumePlatformBlurHostHelper$sam$java_lang_Runnable$0(volumePlatformBlurHostHelper$$ExternalSyntheticLambda0));
        }
        if (oplusVolumeSettingsButton.getWidth() > 0 && oplusVolumeSettingsButton.getHeight() > 0) {
            clearLayoutChangeListener(oplusVolumeSettingsButton);
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        View.OnLayoutChangeListener onLayoutChangeListenerRemove = this.pendingLayoutListeners.remove(oplusVolumeSettingsButton);
        if (onLayoutChangeListenerRemove != null) {
            oplusVolumeSettingsButton.removeOnLayoutChangeListener(onLayoutChangeListenerRemove);
        }
        this.pendingLayoutListeners.put(oplusVolumeSettingsButton, anonymousClass1);
        oplusVolumeSettingsButton.addOnLayoutChangeListener(anonymousClass1);
    }

    public final void assignVolumeBarBackground(View view, OplusVolumeSeekBar oplusVolumeSeekBar, int i) {
        VolumePlatformBlurHostHelper$assignVolumeBarBackground$assign$1 volumePlatformBlurHostHelper$assignVolumeBarBackground$assign$1 = new VolumePlatformBlurHostHelper$assignVolumeBarBackground$assign$1();
        volumePlatformBlurHostHelper$assignVolumeBarBackground$assign$1.$slider = oplusVolumeSeekBar;
        volumePlatformBlurHostHelper$assignVolumeBarBackground$assign$1.this$0 = this;
        volumePlatformBlurHostHelper$assignVolumeBarBackground$assign$1.$stream = i;
        volumePlatformBlurHostHelper$assignVolumeBarBackground$assign$1.$rootView = view;
        VarHandle.storeStoreFence();
        if (!VolumeBlurManager.isVolumePlatformBlurEnabled(getContext()) || view.isAttachedToWindow()) {
            volumePlatformBlurHostHelper$assignVolumeBarBackground$assign$1.run();
        } else {
            view.post(volumePlatformBlurHostHelper$assignVolumeBarBackground$assign$1);
        }
    }

    public final void bindSideAccessory(View view, View view2) {
        VolumeMaterialCapability volumeMaterialCapabilityResolve = VolumeMaterialCapability.Companion.resolve(getContext(), this.themeRepo.isDefaultTheme());
        VolumePlatformBlurHostHelper$$ExternalSyntheticLambda1 volumePlatformBlurHostHelper$$ExternalSyntheticLambda1 = new VolumePlatformBlurHostHelper$$ExternalSyntheticLambda1();
        volumePlatformBlurHostHelper$$ExternalSyntheticLambda1.f$0 = volumeMaterialCapabilityResolve;
        volumePlatformBlurHostHelper$$ExternalSyntheticLambda1.f$1 = view2;
        volumePlatformBlurHostHelper$$ExternalSyntheticLambda1.f$2 = this;
        volumePlatformBlurHostHelper$$ExternalSyntheticLambda1.f$3 = view;
        VarHandle.storeStoreFence();
        if (!VolumeBlurManager.isVolumePlatformBlurEnabled(getContext()) || view.isAttachedToWindow()) {
            volumePlatformBlurHostHelper$$ExternalSyntheticLambda1.invoke();
        } else {
            view.post(new VolumePlatformBlurHostHelper$sam$java_lang_Runnable$0(volumePlatformBlurHostHelper$$ExternalSyntheticLambda1));
        }
        if (!volumeMaterialCapabilityResolve.getUsesPlatformPaint()) {
            clearLayoutChangeListener(view2);
            return;
        }
        VolumePlatformBlurHostHelper$assignSideAccessoryBackground$1 volumePlatformBlurHostHelper$assignSideAccessoryBackground$1 = new VolumePlatformBlurHostHelper$assignSideAccessoryBackground$1();
        volumePlatformBlurHostHelper$assignSideAccessoryBackground$1.this$0 = this;
        volumePlatformBlurHostHelper$assignSideAccessoryBackground$1.$rootView = view;
        volumePlatformBlurHostHelper$assignSideAccessoryBackground$1.wasReady = access$isSideAccessoryReadyForPlatformBlur(this, view2);
        VarHandle.storeStoreFence();
        View.OnLayoutChangeListener onLayoutChangeListenerRemove = this.pendingLayoutListeners.remove(view2);
        if (onLayoutChangeListenerRemove != null) {
            view2.removeOnLayoutChangeListener(onLayoutChangeListenerRemove);
        }
        this.pendingLayoutListeners.put(view2, volumePlatformBlurHostHelper$assignSideAccessoryBackground$1);
        view2.addOnLayoutChangeListener(volumePlatformBlurHostHelper$assignSideAccessoryBackground$1);
    }

    public final void bindSideAccessoryPlatformBlur(View view, View view2) {
        VolumeBgBlurRuntime.Companion.getClass();
        if (VolumeBgBlurRuntime.Companion.isInstalledLeaseActive() && this.themeRepo.isDefaultTheme() && VolumeBlurManager.isVolumePlatformBlurEnabled(getContext())) {
            if (OplusVolumeBlurDrawableFinder.findPlatformAutoBlurDrawable(view2.getBackground()) == null) {
                view2.setBackground(VolumeBlurManager.INSTANCE.getVolumeSideAccessoryBackground(getContext(), view, view2, ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.getMIsDefaultVolumeTheme()));
            }
            VolumeBlurManager.syncSideAccessoryElevationAndOutline(view2, this.themeRepo.isDefaultTheme(), getContext().getResources().getDimension(R.dimen.volume_vertical_button_radius));
            VolumeBlurManager.applyVolumeBarPanelBottomAmount(view2, VolumeBlurManager.getVolumeBarPanelBottomAmount(), false);
            OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton = view2 instanceof OplusVolumeSideAccessoryButton ? (OplusVolumeSideAccessoryButton) view2 : null;
            if (oplusVolumeSideAccessoryButton != null) {
                oplusVolumeSideAccessoryButton.refreshIconTintForPlatformBlur();
            }
        }
    }

    public final void clearBarBackgroundCache() {
        View view;
        Runnable runnable = this.pendingSideAccessoryBlurRefresh;
        if (runnable != null && (view = this.pendingSideAccessoryBlurRefreshRoot) != null) {
            view.removeCallbacks(runnable);
        }
        this.pendingSideAccessoryBlurRefresh = null;
        this.pendingSideAccessoryBlurRefreshRoot = null;
        for (Map.Entry<View, View.OnLayoutChangeListener> entry : this.pendingLayoutListeners.entrySet()) {
            entry.getKey().removeOnLayoutChangeListener(entry.getValue());
        }
        this.pendingLayoutListeners.clear();
        this.barBackgroundMap.clear();
    }

    public final void clearLayoutChangeListener(View view) {
        View.OnLayoutChangeListener onLayoutChangeListenerRemove = this.pendingLayoutListeners.remove(view);
        if (onLayoutChangeListenerRemove != null) {
            view.removeOnLayoutChangeListener(onLayoutChangeListenerRemove);
        }
    }

    public final void clearPanelBackgroundCache() {
        this.panelBackground = null;
    }

    public final void enterSideCaptureWhenSettled(Function0 function0) {
        VolumeBlurManager.setVolumeSideIdleBlur(false);
        function0.invoke();
    }

    public final void forEachBarLikeHost(Function1 function1) {
        Iterator it = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).volumeRows().iterator();
        while (it.hasNext()) {
            OplusVolumeSeekBar slider = ((OplusVolumeRow) it.next()).getSlider();
            if (slider != null) {
                function1.invoke(slider);
            }
        }
        Iterator it2 = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).sideAccessoryHosts().iterator();
        while (it2.hasNext()) {
            function1.invoke(it2.next());
        }
        OplusVolumeSettingsButton oplusVolumeSettingsButton = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mSettingsButton;
        if (oplusVolumeSettingsButton != null) {
            function1.invoke(oplusVolumeSettingsButton);
        }
    }

    public final void handoffPanelToSideForReshow() {
        AutoBlurDrawable autoBlurDrawableFindAutoBlurDrawable = OplusVolumeBlurDrawableFinder.findAutoBlurDrawable(this.panelBackground);
        if (autoBlurDrawableFindAutoBlurDrawable != null) {
            OplusVolumeAutoBlurAnimHelper.applyBlurAmount(autoBlurDrawableFindAutoBlurDrawable, 0.0f);
        }
        VolumeBlurManager.setVolumeBarPanelBottomAmount(0.0f);
        Iterator it = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).volumeRows().iterator();
        while (it.hasNext()) {
            OplusVolumeSeekBar slider = ((OplusVolumeRow) it.next()).getSlider();
            if (slider != null) {
                VolumeBlurManager.applyVolumeBarPanelBottomAmount(slider, 0.0f, true);
            }
        }
        Iterator it2 = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).sideAccessoryHosts().iterator();
        while (it2.hasNext()) {
            VolumeBlurManager.applyVolumeBarPanelBottomAmount((View) it2.next(), 0.0f, true);
        }
        OplusVolumeSettingsButton oplusVolumeSettingsButton = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mSettingsButton;
        if (oplusVolumeSettingsButton != null) {
            VolumeBlurManager.applySettingsButtonMixColors(oplusVolumeSettingsButton);
        }
    }

    public final void initPanelOnAttach(View view) {
        if (this.panelBackground == null) {
            this.panelBackground = VolumeBlurManager.INSTANCE.getVolumePanelBackground(getContext(), ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.getMIsDefaultVolumeTheme(), view, ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.getCornerRadius());
        }
        Drawable drawable = this.panelBackground;
        if (drawable == null) {
            return;
        }
        ViewGroup viewGroup = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView;
        if (viewGroup != null) {
            view = viewGroup;
        }
        view.setBackground(drawable);
        if (((OplusVolumeDialogView$initODICaptionsH$1) this.host).isExpanded()) {
            return;
        }
        AutoBlurDrawable autoBlurDrawableFindAutoBlurDrawable = OplusVolumeBlurDrawableFinder.findAutoBlurDrawable(drawable);
        if (autoBlurDrawableFindAutoBlurDrawable != null) {
            OplusVolumeAutoBlurAnimHelper.applyBlurAmount(autoBlurDrawableFindAutoBlurDrawable, 0.0f);
        } else {
            drawable.setAlpha(0);
        }
    }

    public final boolean isKeepablePlatformBackground(Drawable drawable) {
        if (drawable == null) {
            return false;
        }
        return (VolumeBlurManager.isVolumePlatformBlurEnabled(getContext()) && OplusVolumeBlurDrawableFinder.findPlatformAutoBlurDrawable(drawable) == null) ? false : true;
    }

    public final void mountPanelBackground() {
        ViewGroup viewGroup = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView;
        if (viewGroup == null) {
            return;
        }
        if (this.panelBackground == null) {
            initPanelOnAttach(viewGroup);
        }
        Drawable drawable = this.panelBackground;
        if (drawable != null) {
            viewGroup.setBackground(drawable);
        }
    }

    public final void onBarBackgroundsCleared(boolean z) {
        if (!z) {
            if (!VolumeBlurManager.isVolumePlatformBlurEnabled(getContext()) || !((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.getMIsDefaultVolumeTheme()) {
                for (OplusVolumeRow oplusVolumeRow : ((OplusVolumeDialogView$initODICaptionsH$1) this.host).volumeRows()) {
                    OplusVolumeSeekBar slider = oplusVolumeRow.getSlider();
                    if (slider != null) {
                        slider.mMaterialHost.removeOutline();
                    }
                    OplusVolumeSeekBar slider2 = oplusVolumeRow.getSlider();
                    if (slider2 != null) {
                        slider2.releaseProgressPlatformBlur();
                    }
                    OplusVolumeSeekBar slider3 = oplusVolumeRow.getSlider();
                    if (slider3 != null) {
                        slider3.setBackground(null);
                    }
                }
            }
            OplusVolumeSettingsButton oplusVolumeSettingsButton = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mSettingsButton;
            if (oplusVolumeSettingsButton != null) {
                oplusVolumeSettingsButton.setBackground(null);
            }
        }
        clearBarBackgroundCache();
    }

    public final void onSideEnterAnimationEnded() {
        ViewGroup viewGroup;
        if (((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.getMIsDefaultVolumeTheme() && VolumeBlurManager.isVolumePlatformBlurEnabled(getContext()) && (viewGroup = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView) != null) {
            viewGroup.isAttachedToWindow();
        }
    }

    public final Drawable panelBackgroundDrawable() {
        return this.panelBackground;
    }

    public final void registerOliveTuning() {
        VolumePlatformBlurHostHelper$$ExternalSyntheticLambda2 volumePlatformBlurHostHelper$$ExternalSyntheticLambda2 = new VolumePlatformBlurHostHelper$$ExternalSyntheticLambda2();
        volumePlatformBlurHostHelper$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.oliveRefreshAction = volumePlatformBlurHostHelper$$ExternalSyntheticLambda2;
        VolumeBlurMixColorParams.INSTANCE.bindProcessOliveTuning(getContext(), volumePlatformBlurHostHelper$$ExternalSyntheticLambda2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.oplus.systemui.volume.utils.material.VolumePlatformBlurHostHelper$scheduleSideAccessoryBlurCaptureRefresh$1, java.lang.Object, java.lang.Runnable] */
    public final void scheduleSideAccessoryBlurCaptureRefresh() {
        ViewGroup viewGroup;
        View view;
        VolumeBgBlurRuntime.Companion.getClass();
        if (VolumeBgBlurRuntime.Companion.isInstalledLeaseActive() && VolumeBlurManager.isVolumePlatformBlurEnabled(getContext()) && ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.getMIsDefaultVolumeTheme() && (viewGroup = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView) != 0) {
            Runnable runnable = this.pendingSideAccessoryBlurRefresh;
            if (runnable != null && (view = this.pendingSideAccessoryBlurRefreshRoot) != null) {
                view.removeCallbacks(runnable);
            }
            this.pendingSideAccessoryBlurRefresh = null;
            this.pendingSideAccessoryBlurRefreshRoot = null;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ?? runnableC23031 = new RunnableC23031();
            runnableC23031.this$0 = this;
            runnableC23031.$refresh = ref$ObjectRef;
            runnableC23031.$root = viewGroup;
            VarHandle.storeStoreFence();
            ref$ObjectRef.element = runnableC23031;
            this.pendingSideAccessoryBlurRefresh = runnableC23031;
            this.pendingSideAccessoryBlurRefreshRoot = viewGroup;
            viewGroup.post(runnableC23031);
        }
    }

    public final void unregisterOliveTuning() {
        Function0 function0 = this.oliveRefreshAction;
        if (function0 == null) {
            return;
        }
        this.oliveRefreshAction = null;
        VolumeBlurMixColorParams.INSTANCE.unbindProcessOliveTuning(function0);
    }
}
