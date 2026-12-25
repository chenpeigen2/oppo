package com.oplus.systemui.volume.utils.material;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplus.systemui.volume.utils.material.VolumeBgBlurChainLog;
import com.oplus.systemui.volume.view.OplusVolumeDialogView$initODICaptionsH$1;
import com.oplus.systemui.volume.view.OplusVolumeRow;
import com.oplus.systemui.volume.view.OplusVolumeSideAccessoryButton;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumeBgBlurRuntime {
    public static final Companion Companion = new Companion();
    private static volatile WeakReference<VolumeBgBlurRuntime> installed;
    private final VolumeBgBlurBinders binders;
    private final ViewTreeObserver.OnGlobalLayoutListener captureLayoutListener;
    public boolean captureLayoutRegistered;
    private View captureLayoutRoot;
    private final VolumePlatformBlurHostHelper helper;
    private final VolumeBgBlurHost host;
    private Phase phase = Phase.Idle;
    private final VolumePlatformBlurSession session;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static boolean isInstalledLeaseActive() {
            VolumeBgBlurRuntime volumeBgBlurRuntime;
            WeakReference weakReference = VolumeBgBlurRuntime.installed;
            return (weakReference == null || (volumeBgBlurRuntime = (VolumeBgBlurRuntime) weakReference.get()) == null || !volumeBgBlurRuntime.isLeaseActive()) ? false : true;
        }

        public final void install(VolumeBgBlurRuntime volumeBgBlurRuntime) {
            VolumeBgBlurRuntime.installed = new WeakReference(volumeBgBlurRuntime);
        }

        public final void onSeekBarAttached(OplusVolumeSeekBar oplusVolumeSeekBar) {
            VolumeBgBlurRuntime volumeBgBlurRuntime;
            WeakReference weakReference = VolumeBgBlurRuntime.installed;
            if (weakReference == null || (volumeBgBlurRuntime = (VolumeBgBlurRuntime) weakReference.get()) == null) {
                return;
            }
            volumeBgBlurRuntime.bindAttachedSeekBar(oplusVolumeSeekBar);
        }

        public final void uninstall(VolumeBgBlurRuntime volumeBgBlurRuntime) {
            WeakReference weakReference = VolumeBgBlurRuntime.installed;
            VolumeBgBlurRuntime volumeBgBlurRuntime2 = weakReference != null ? (VolumeBgBlurRuntime) weakReference.get() : null;
            if (volumeBgBlurRuntime2 == null || volumeBgBlurRuntime2 == volumeBgBlurRuntime) {
                VolumeBgBlurRuntime.installed = null;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Phase {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Phase[] $VALUES;
        public static final Phase Gone;
        public static final Phase Idle;
        public static final Phase Showing;

        static {
            Phase phase = new Phase("Idle", 0);
            Idle = phase;
            Phase phase2 = new Phase("Showing", 1);
            Showing = phase2;
            Phase phase3 = new Phase("Gone", 2);
            Gone = phase3;
            Phase[] phaseArr = {phase, phase2, phase3};
            $VALUES = phaseArr;
            $ENTRIES = EnumEntriesKt.enumEntries(phaseArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Phase valueOf(String str) {
            return (Phase) Enum.valueOf(Phase.class, str);
        }

        public static Phase[] values() {
            return (Phase[]) $VALUES.clone();
        }
    }

    public VolumeBgBlurRuntime(VolumePlatformBlurSession volumePlatformBlurSession, VolumePlatformBlurHostHelper volumePlatformBlurHostHelper, VolumeBgBlurHost volumeBgBlurHost) {
        this.session = volumePlatformBlurSession;
        this.helper = volumePlatformBlurHostHelper;
        this.host = volumeBgBlurHost;
        this.binders = new VolumeBgBlurBinders(volumePlatformBlurHostHelper);
        VolumeBgBlurRuntime$captureLayoutListener$1 volumeBgBlurRuntime$captureLayoutListener$1 = new VolumeBgBlurRuntime$captureLayoutListener$1();
        volumeBgBlurRuntime$captureLayoutListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.captureLayoutListener = volumeBgBlurRuntime$captureLayoutListener$1;
        Companion.install(this);
    }

    public static final void onSeekBarAttached(OplusVolumeSeekBar oplusVolumeSeekBar) {
        Companion.onSeekBarAttached(oplusVolumeSeekBar);
    }

    public final void applyCaptureRegionUpdate() {
        ViewGroup viewGroup;
        if (VolumeBlurManager.isVolumePlatformBlurEnabled(((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.getContext()) && (viewGroup = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView) != null) {
            VolumeBlurCaptureRegionManager.INSTANCE.applyCaptureRegionUpdate(viewGroup, ((OplusVolumeDialogView$initODICaptionsH$1) this.host).isExpanded(), VolumeBgBlurHostKt.sideUnionHosts(this.host), VolumeBgBlurHostKt.panelCaptureHosts(this.host));
        }
    }

    public final void bindAccessoryIfReady(OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton) {
        ViewGroup viewGroup;
        if (this.phase == Phase.Showing && ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.isSliderShowing() && (viewGroup = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView) != null && viewGroup.isAttachedToWindow() && oplusVolumeSideAccessoryButton.isAttachedToWindow() && oplusVolumeSideAccessoryButton.isShown() && oplusVolumeSideAccessoryButton.getWidth() > 0 && oplusVolumeSideAccessoryButton.getHeight() > 0) {
            this.binders.bindAccessoryBg(viewGroup, oplusVolumeSideAccessoryButton);
            applyCaptureRegionUpdate();
        }
    }

    public final void bindAttachedSeekBar(OplusVolumeSeekBar oplusVolumeSeekBar) {
        ViewGroup viewGroup;
        OplusVolumeRow oplusVolumeRowFindTaggedVolumeRow;
        if (this.phase != Phase.Showing || (viewGroup = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView) == null || (oplusVolumeRowFindTaggedVolumeRow = VolumeBgBlurHostKt.findTaggedVolumeRow(oplusVolumeSeekBar)) == null) {
            return;
        }
        this.binders.bindSeekBarIfNeeded(oplusVolumeSeekBar, viewGroup, oplusVolumeRowFindTaggedVolumeRow.getStream());
    }

    public final void bindRow(OplusVolumeRow oplusVolumeRow) {
        ViewGroup viewGroup;
        if (this.phase == Phase.Showing && (viewGroup = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView) != null) {
            this.binders.bindVolumeBarBg(viewGroup, oplusVolumeRow);
        }
    }

    public final void bindVisibleHosts() {
        ViewGroup viewGroup;
        if (this.phase == Phase.Showing && ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.isSliderShowing() && (viewGroup = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView) != null) {
            this.binders.bindVolumePanelBg(viewGroup);
            Iterator<T> it = VolumeBgBlurHostKt.visibleRows(this.host).iterator();
            while (it.hasNext()) {
                this.binders.bindVolumeBarBg(viewGroup, (OplusVolumeRow) it.next());
            }
            Iterator it2 = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).sideAccessoryHosts().iterator();
            while (it2.hasNext()) {
                this.binders.bindAccessoryBg(viewGroup, (View) it2.next());
            }
            if (((OplusVolumeDialogView$initODICaptionsH$1) this.host).isExpanded()) {
                this.binders.bindSettingsBtnBg(viewGroup, ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mSettingsButton);
            }
            applyCaptureRegionUpdate();
        }
    }

    public final boolean isLeaseActive() {
        return this.phase == Phase.Showing;
    }

    public final void onDialogViewAttached() {
        Companion.install(this);
        if (this.phase != Phase.Showing) {
            return;
        }
        registerCaptureLayoutListener();
        bindVisibleHosts();
    }

    public final void onSideVolumeShow() {
        if (this.phase != Phase.Showing) {
            return;
        }
        VolumeBgBlurChainLog.log$default(VolumeBgBlurChainLog.Phase.USE, "VolumeBgBlurRuntime.onSideVolumeShow", ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView, VolumeBgBlurChainLog.SURFACE_ENGINE, "keepLease", 32);
        this.helper.handoffPanelToSideForReshow();
        setPanelAmount(0.0f, false);
        bindVisibleHosts();
        resumeCaptureIfNeeded();
    }

    public final void onVolumeDialogDismiss(boolean z) {
        VolumeBgBlurChainLog.log$default(VolumeBgBlurChainLog.Phase.RELEASE, "VolumeBgBlurRuntime.onVolumeDialogDismiss", ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView, VolumeBgBlurChainLog.SURFACE_ENGINE, "phase=" + this.phase + " expectDetach=" + z, 32);
        Phase phase = this.phase;
        Phase phase2 = Phase.Gone;
        if (phase == phase2 || phase == Phase.Idle) {
            unregisterCaptureLayoutListener();
            return;
        }
        this.session.clearResources(z);
        unregisterCaptureLayoutListener();
        VolumeBlurCaptureRegionManager.INSTANCE.getClass();
        VolumeBlurCaptureRegionManager.clearLastRegion();
        this.phase = phase2;
    }

    public final void onVolumeDialogShow() {
        Phase phase = this.phase;
        Phase phase2 = Phase.Showing;
        if (phase == phase2) {
            bindVisibleHosts();
            resumeCaptureIfNeeded();
            return;
        }
        ViewGroup viewGroup = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView;
        if (viewGroup == null) {
            return;
        }
        boolean zIsVolumePlatformBlurEnabled = VolumeBlurManager.isVolumePlatformBlurEnabled(((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.getContext());
        VolumeBgBlurChainLog.log$default(VolumeBgBlurChainLog.Phase.USE, "VolumeBgBlurRuntime.onVolumeDialogShow", viewGroup, VolumeBgBlurChainLog.SURFACE_ENGINE, IconProvider$$ExternalSyntheticOutline0.m("expanded=", " platform=", " acquireLease", ((OplusVolumeDialogView$initODICaptionsH$1) this.host).isExpanded(), zIsVolumePlatformBlurEnabled), 32);
        if (!zIsVolumePlatformBlurEnabled || this.session.activeBlurService()) {
            this.phase = phase2;
            registerCaptureLayoutListener();
            bindVisibleHosts();
            setPanelAmount(((OplusVolumeDialogView$initODICaptionsH$1) this.host).isExpanded() ? 1.0f : 0.0f, true);
        }
    }

    public final void onVolumePanelExpanded() {
        if (this.phase != Phase.Showing) {
            onVolumeDialogShow();
            return;
        }
        VolumeBgBlurChainLog.log$default(VolumeBgBlurChainLog.Phase.USE, "VolumeBgBlurRuntime.onPanelExpanded", ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView, VolumeBgBlurChainLog.SURFACE_ENGINE, "keepLease", 32);
        this.helper.mountPanelBackground();
        bindVisibleHosts();
    }

    public final void registerCaptureLayoutListener() {
        ViewGroup viewGroup;
        if (VolumeBlurManager.isVolumePlatformBlurEnabled(((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.getContext()) && (viewGroup = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView) != null && viewGroup.isAttachedToWindow()) {
            if (this.captureLayoutRegistered && this.captureLayoutRoot == viewGroup) {
                return;
            }
            unregisterCaptureLayoutListener();
            ViewTreeObserver viewTreeObserver = viewGroup.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnGlobalLayoutListener(this.captureLayoutListener);
                this.captureLayoutRoot = viewGroup;
                this.captureLayoutRegistered = true;
            }
        }
    }

    public final void resumeCaptureIfNeeded() {
        if (this.phase != Phase.Showing) {
            return;
        }
        registerCaptureLayoutListener();
    }

    public final void setPanelAmount(float f, boolean z) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        ViewGroup viewGroup = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.mDialogView;
        Drawable drawablePanelBackgroundDrawable = this.helper.panelBackgroundDrawable();
        if (drawablePanelBackgroundDrawable == null) {
            drawablePanelBackgroundDrawable = viewGroup != null ? viewGroup.getBackground() : null;
        }
        AutoBlurDrawable autoBlurDrawableFindAutoBlurDrawable = OplusVolumeBlurDrawableFinder.findAutoBlurDrawable(drawablePanelBackgroundDrawable);
        if (autoBlurDrawableFindAutoBlurDrawable != null) {
            OplusVolumeAutoBlurAnimHelper.applyBlurAmount(autoBlurDrawableFindAutoBlurDrawable, fCoerceIn);
        }
        if (z) {
            this.helper.applyBarPanelBottomProgress(fCoerceIn);
        }
    }

    public final void unregisterCaptureLayoutListener() {
        View view = this.captureLayoutRoot;
        this.captureLayoutRoot = null;
        this.captureLayoutRegistered = false;
        ViewTreeObserver viewTreeObserver = view != null ? view.getViewTreeObserver() : null;
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this.captureLayoutListener);
    }
}
