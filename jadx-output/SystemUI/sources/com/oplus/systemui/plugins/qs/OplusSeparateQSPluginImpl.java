package com.oplus.systemui.plugins.qs;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.annotations.DependsOn;
import com.android.systemui.plugins.annotations.ProtectedReturn;
import com.android.systemui.plugins.annotations.Requirements;
import com.android.systemui.plugins.annotations.Requires;
import com.android.systemui.plugins.qs.IHostAbility;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.plugins.qs.SepTileSpecRepository;
import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplus.systemui.plugins.qs.animator.QSPanelAnimatorManager;
import com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction;
import com.oplus.systemui.plugins.qs.customize.SepQSPipelineCoreStartable;
import com.oplus.systemui.plugins.qs.customize.viewmodel.OplusSeparateTileNameState;
import com.oplus.systemui.plugins.qs.dagger.DaggerSeparateQSComponent$SeparateQSComponentImpl;
import com.oplus.systemui.plugins.qs.dagger.DaggerSeparateQSComponent$SeparateQSViewComponentFactory;
import com.oplus.systemui.plugins.qs.dagger.DaggerSeparateQSComponent$SeparateQsGuideComponentBuilder;
import com.oplus.systemui.plugins.qs.dagger.SeparateQSComponent;
import com.oplus.systemui.plugins.qs.dagger.SeparateQSInitial;
import com.oplus.systemui.plugins.qs.dagger.SeparateQSViewComponent;
import com.oplus.systemui.plugins.qs.dagger.SeparateQsGuideComponent;
import com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpUtils;
import com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualManager;
import com.oplus.systemui.plugins.qs.util.QSThreadUtil;
import com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnap;
import com.oplus.systemui.qs.base.widget.recyclerview.OplusPagerStaggerSnapHelper;
import com.oplus.systemui.qs.base.widget.recyclerview.ParallelCOUIRecyclerView;
import com.oplus.systemui.qs.base.widget.recyclerview.StaggeredPagerLayoutManager;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.scenario.QSScenarioAnimListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@DependsOn(target = QSSpecialModeUpdateMonitor.class)
@Requirements({@Requires(target = OplusSeparateQSPlugin.class, version = 1), @Requires(target = QSSpecialModeUpdateMonitor.class, version = 1)})
/* loaded from: classes.dex */
public final class OplusSeparateQSPluginImpl implements OplusSeparateQSPlugin {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusSeparateQSPluginImpl";
    private static OplusSeparateQSPlugin.IStub proxy;
    private SeparateQSComponent daggerComponent;
    private OplusQsGuideSpiritualManager guideManager;
    private OplusQSRootView qsPanelView;
    private OplusQSRootViewComponent qsPanelViewController;
    private List<CoreStartable> startables = new ArrayList();
    private Context sysuiContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public final OplusSeparateQSPlugin.IStub getProxy() {
            return OplusSeparateQSPluginImpl.proxy;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.OplusSeparateQSPluginImpl$bindStub$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusSeparateQSPluginImpl this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0.guideManager == null) {
                        OplusSeparateQSPluginImpl oplusSeparateQSPluginImpl = this.this$0;
                        oplusSeparateQSPluginImpl.guideManager = OplusSeparateQSPluginImpl.access$generateGuideManager(oplusSeparateQSPluginImpl);
                    }
                    OplusQsGuideSpiritualManager oplusQsGuideSpiritualManager = this.this$0.guideManager;
                    if (oplusQsGuideSpiritualManager != null) {
                        oplusQsGuideSpiritualManager.handlePluginBind();
                        break;
                    }
                    break;
                default:
                    OplusQsGuideSpiritualManager oplusQsGuideSpiritualManager2 = this.this$0.guideManager;
                    if (oplusQsGuideSpiritualManager2 != null) {
                        LogUtil.i$default(LogUtil.TAG_QS, "OplusQsGuideSpiritualManager", " handlePluginDestroy", null, 8);
                        oplusQsGuideSpiritualManager2.releaseGuide();
                    }
                    this.this$0.guideManager = null;
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.OplusSeparateQSPluginImpl$onSeparateModeChange$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class RunnableC21341 implements Runnable {
        public /* synthetic */ boolean $isSeparateMode;
        public /* synthetic */ OplusSeparateQSPluginImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            boolean z = this.$isSeparateMode;
            OplusSeparateQSPluginImpl oplusSeparateQSPluginImpl = this.this$0;
            if (!z) {
                OplusQsGuideSpiritualManager oplusQsGuideSpiritualManager = oplusSeparateQSPluginImpl.guideManager;
                if (oplusQsGuideSpiritualManager != null) {
                    oplusQsGuideSpiritualManager.onSeparateModeChange(false);
                    return;
                }
                return;
            }
            if (oplusSeparateQSPluginImpl.guideManager == null) {
                OplusSeparateQSPluginImpl oplusSeparateQSPluginImpl2 = this.this$0;
                oplusSeparateQSPluginImpl2.guideManager = OplusSeparateQSPluginImpl.access$generateGuideManager(oplusSeparateQSPluginImpl2);
            }
            OplusQsGuideSpiritualManager oplusQsGuideSpiritualManager2 = this.this$0.guideManager;
            if (oplusQsGuideSpiritualManager2 != null) {
                oplusQsGuideSpiritualManager2.onSeparateModeChange(true);
            }
        }
    }

    public static final OplusQsGuideSpiritualManager access$generateGuideManager(OplusSeparateQSPluginImpl oplusSeparateQSPluginImpl) {
        OplusQsGuideSpiritualManager guideManager;
        SeparateQSComponent separateQSComponent;
        SeparateQsGuideComponent.Builder guideComponent;
        Context context = oplusSeparateQSPluginImpl.sysuiContext;
        if (context == null || proxy == null) {
            return null;
        }
        boolean zIsNeedGuide = OplusQsGuideSpUtils.isNeedGuide(context);
        if (!zIsNeedGuide || (separateQSComponent = oplusSeparateQSPluginImpl.daggerComponent) == null || (guideComponent = ((DaggerSeparateQSComponent$SeparateQSComponentImpl) separateQSComponent).getGuideComponent()) == null) {
            guideManager = null;
        } else {
            DaggerSeparateQSComponent$SeparateQsGuideComponentBuilder daggerSeparateQSComponent$SeparateQsGuideComponentBuilder = (DaggerSeparateQSComponent$SeparateQsGuideComponentBuilder) guideComponent;
            daggerSeparateQSComponent$SeparateQsGuideComponentBuilder.inject = context;
            Handler workHandler = QSThreadUtil.getWorkHandler();
            workHandler.getClass();
            daggerSeparateQSComponent$SeparateQsGuideComponentBuilder.inject2 = workHandler;
            guideManager = daggerSeparateQSComponent$SeparateQsGuideComponentBuilder.build().getGuideManager();
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "isNeedGuide: " + zIsNeedGuide + ",  new guideManager = " + guideManager, null, 8);
        return guideManager;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public void addScenarioAnimatorCallback(QSScenarioAnimListener qSScenarioAnimListener) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            oplusQSRootViewComponent.addScenarioAnimatorCallback(qSScenarioAnimListener);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public String backupTiles() {
        Object next;
        String strBackupTiles;
        Iterator<T> it = this.startables.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((CoreStartable) next) instanceof SepQSPipelineCoreStartable) {
                break;
            }
        }
        CoreStartable coreStartable = (CoreStartable) next;
        SepQSPipelineCoreStartable sepQSPipelineCoreStartable = coreStartable instanceof SepQSPipelineCoreStartable ? (SepQSPipelineCoreStartable) coreStartable : null;
        return (sepQSPipelineCoreStartable == null || (strBackupTiles = sepQSPipelineCoreStartable.backupTiles()) == null) ? "" : strBackupTiles;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public void bindStub(OplusSeparateQSPlugin.IStub iStub) {
        Map<Class<?>, Provider> startables;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "bindStub = " + iStub, null, 8);
        proxy = iStub;
        Context context = this.sysuiContext;
        if (this.daggerComponent == null && context != null) {
            this.daggerComponent = SeparateQSInitial.Companion.getInstance().getSeparateQSComponent(new ContextInstance(context), iStub);
        }
        OplusQSSpecialModeProvider.Companion.getInstance().bindStub(iStub);
        OplusSeparateTileNameState.Companion.getInstance().bindStub(iStub);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        QSThreadUtil.runOnWorkThread(anonymousClass1);
        this.startables.clear();
        SeparateQSComponent separateQSComponent = this.daggerComponent;
        if (separateQSComponent == null || (startables = ((DaggerSeparateQSComponent$SeparateQSComponentImpl) separateQSComponent).getStartables()) == null) {
            return;
        }
        Iterator<Map.Entry<Class<?>, Provider>> it = startables.entrySet().iterator();
        while (it.hasNext()) {
            CoreStartable coreStartable = (CoreStartable) it.next().getValue().get();
            List<CoreStartable> list = this.startables;
            coreStartable.getClass();
            list.add(coreStartable);
            ((SepQSPipelineCoreStartable) coreStartable).start();
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public void clickTile(ComponentName componentName) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            oplusQSRootViewComponent.clickTile(componentName);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void closeCustomize(boolean z) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            oplusQSRootViewComponent.exitEditMode(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public void collapseQSPanel(boolean z, boolean z2, boolean z3, Function0 function0) throws Resources.NotFoundException {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (z) {
            if (oplusQSRootViewComponent != null) {
                OplusQSRootViewComponent.collapseQSPanel$default(oplusQSRootViewComponent, z3, function0, 2);
            }
        } else if (oplusQSRootViewComponent != null) {
            oplusQSRootViewComponent.collapseQSPanelWithoutAnimate(z2, function0);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void disable(int i, int i2, int i3, boolean z) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            oplusQSRootViewComponent.disable(i, i2, i3, z);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        OplusQSRootView oplusQSRootView = this.qsPanelView;
        if (oplusQSRootView != null) {
            return oplusQSRootView.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public void dump(PrintWriter printWriter, String[] strArr) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            oplusQSRootViewComponent.dump(printWriter, strArr);
        }
        OplusQsGuideSpiritualManager oplusQsGuideSpiritualManager = this.guideManager;
        if (oplusQsGuideSpiritualManager != null) {
            oplusQsGuideSpiritualManager.dump(printWriter, strArr);
        }
        Iterator<T> it = this.startables.iterator();
        while (it.hasNext()) {
            ((CoreStartable) it.next()).dump(printWriter, strArr);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void endPagerFlingAnimation() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            COUIRecyclerView cOUIRecyclerView = oplusQSRootViewComponent.otherTilesContainerView;
            if (cOUIRecyclerView == null) {
                cOUIRecyclerView = null;
            }
            RecyclerView.LayoutManager layoutManager = cOUIRecyclerView.getLayoutManager();
            StaggeredPagerLayoutManager staggeredPagerLayoutManager = layoutManager instanceof StaggeredPagerLayoutManager ? (StaggeredPagerLayoutManager) layoutManager : null;
            if (staggeredPagerLayoutManager != null) {
                Object onFlingListener = staggeredPagerLayoutManager.getRecyclerView().getOnFlingListener();
                IPagerSnap iPagerSnap = onFlingListener instanceof IPagerSnap ? (IPagerSnap) onFlingListener : null;
                if (iPagerSnap != null) {
                    ((OplusPagerStaggerSnapHelper) iPagerSnap).endFlingAnimation();
                }
            }
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void expandQSPanel(boolean z, boolean z2) throws Resources.NotFoundException {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (z) {
            if (oplusQSRootViewComponent != null) {
                oplusQSRootViewComponent.expandQSPanel(z2);
            }
        } else if (oplusQSRootViewComponent != null) {
            oplusQSRootViewComponent.expandQSPanelWithoutAnimate(z2);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void flingToScenario(boolean z) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            oplusQSRootViewComponent.flingToScenario(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void forceSyncBlurFraction(float f) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            oplusQSRootViewComponent.forceSyncBlurFraction(f);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public Float getBlurFraction() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            return Float.valueOf(oplusQSRootViewComponent.getBlurFraction());
        }
        return null;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public int getBrightnessMirrorLayout() {
        return R.layout.oplus_qs_brightness_layout;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public IBinder getExcludeWindowTokens() {
        OplusQsGuideSpiritualManager oplusQsGuideSpiritualManager = this.guideManager;
        if (oplusQsGuideSpiritualManager != null) {
            return oplusQsGuideSpiritualManager.getExcludeWindowTokens();
        }
        return null;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public Triple<List<View>, List<View>, List<View>> getExtraAnimationViews() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            return oplusQSRootViewComponent.getExtraAnimationViews();
        }
        return null;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public Float getFirstElementShowDistance() {
        QSPanelAnimatorManager qsPanelAnimatorManager;
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        return Float.valueOf(((oplusQSRootViewComponent == null || (qsPanelAnimatorManager = oplusQSRootViewComponent.getQsPanelAnimatorManager()) == null) ? 0.0f : qsPanelAnimatorManager.getDefaultSettingEngine()) * 0.86f);
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public IHostAbility.LayoutConstraint getLayoutConstraint(Context context, SpanSize spanSize, boolean z) {
        CellCalculatorManager.LayoutConstraint layoutConstraint$default = CellCalculatorManager.getLayoutConstraint$default(CellCalculatorManager.Companion.getInstance(context), spanSize, false, z, 10);
        return new IHostAbility.LayoutConstraint(layoutConstraint$default.getCapsuleWidth(), layoutConstraint$default.getCapsuleHeight(), layoutConstraint$default.getLabelMarginTop(), layoutConstraint$default.getLabelSize(), layoutConstraint$default.getLabelLines(), layoutConstraint$default.getLabelLineHeight(), 0, 0, layoutConstraint$default.getInnerContentRatio(), layoutConstraint$default.getInnerMarginRatio(), false, 0, 0, new IHostAbility.TwoXOneTextStyleInfo(layoutConstraint$default.getTwoXOneTextStyleInfo().getTwoXOneLabelTextSize(), layoutConstraint$default.getTwoXOneTextStyleInfo().getTwoXOneLabelDescTextSize(), layoutConstraint$default.getTwoXOneTextStyleInfo().getTwoXOneLabelLineHeight(), layoutConstraint$default.getTwoXOneTextStyleInfo().getTwoXOneLabelDescLineHeight()), 7360, null);
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public List<ViewGroup> getQSContainers() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            return oplusQSRootViewComponent.getQSContainers();
        }
        return null;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public Rect getQSPageViewArea() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            return oplusQSRootViewComponent.getQSPageViewArea();
        }
        return null;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public Pair<List<Rect>, List<Rect>> getQSScrollXHotZone() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            return oplusQSRootViewComponent.getQSScrollXHotZone();
        }
        return null;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public SepTileSpecRepository getSepTileSpecRepository() {
        Object next;
        Iterator<T> it = this.startables.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((CoreStartable) next) instanceof SepQSPipelineCoreStartable) {
                break;
            }
        }
        CoreStartable coreStartable = (CoreStartable) next;
        SepQSPipelineCoreStartable sepQSPipelineCoreStartable = coreStartable instanceof SepQSPipelineCoreStartable ? (SepQSPipelineCoreStartable) coreStartable : null;
        if (sepQSPipelineCoreStartable != null) {
            return sepQSPipelineCoreStartable.getSepTileSpecRepository();
        }
        return null;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public View getSeparateQsFakeView() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            return oplusQSRootViewComponent.getFakeLayout();
        }
        return null;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public View getStatusBarContainer() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            return oplusQSRootViewComponent.getStatusBarContainer();
        }
        return null;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public Integer getStatusBarTopSpacing() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            return Integer.valueOf(oplusQSRootViewComponent.getAreaTop());
        }
        return null;
    }

    @Override // com.android.systemui.plugins.Plugin
    @ProtectedReturn(statement = "return -1;")
    public int getVersion() {
        return super.getVersion();
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void handleIgnoreParentBoundsForScroll(boolean z) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            ParallelCOUIRecyclerView.Companion companion = ParallelCOUIRecyclerView.Companion;
            COUIRecyclerView cOUIRecyclerView = oplusQSRootViewComponent.otherTilesContainerView;
            if (cOUIRecyclerView == null) {
                cOUIRecyclerView = null;
            }
            companion.handleIgnoreParentBoundsForScroll(cOUIRecyclerView, z);
            COUIRecyclerView cOUIRecyclerView2 = oplusQSRootViewComponent.otherTilesContainerView;
            (cOUIRecyclerView2 != null ? cOUIRecyclerView2 : null).requestLayout();
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final boolean isAnimationRunningInSeqEvent() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        return oplusQSRootViewComponent != null && oplusQSRootViewComponent.isTracking && oplusQSRootViewComponent.isYTouchStart;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final boolean isBlurFractionAnimationRunning() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        return oplusQSRootViewComponent != null && oplusQSRootViewComponent.isBlurFractionAnimationRunning();
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final boolean isClosing() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            return oplusQSRootViewComponent.isClosing;
        }
        return false;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final boolean isCustomizing() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        return oplusQSRootViewComponent != null && oplusQSRootViewComponent.isEditMode;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final boolean isFractionAnimationRunning() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        return oplusQSRootViewComponent != null && oplusQSRootViewComponent.isFractionAnimationRunning();
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final boolean isFullyCollapsed() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            return oplusQSRootViewComponent.isFullyCollapsed();
        }
        return true;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final boolean isFullyExpanded() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        return oplusQSRootViewComponent != null && oplusQSRootViewComponent.isFullyExpanded();
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final boolean isQsAnimationRunning() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            return oplusQSRootViewComponent.isQsAnimationRunning();
        }
        return false;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final boolean isQsVisible() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        return oplusQSRootViewComponent == null || ((OplusQSRootView) oplusQSRootViewComponent.mView).getVisibility() == 0;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public void notifyScenarioGuideState(String str) {
        OplusQsGuideSpiritualManager oplusQsGuideSpiritualManager = this.guideManager;
        if (oplusQsGuideSpiritualManager != null) {
            oplusQsGuideSpiritualManager.onScenarioTypeChanged(str);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final boolean onBackPressed() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent == null || !oplusQSRootViewComponent.hideCouiPopup()) {
            OplusQSRootViewComponent oplusQSRootViewComponent2 = this.qsPanelViewController;
            if (oplusQSRootViewComponent2 == null || !oplusQSRootViewComponent2.isAddingMode) {
                if (oplusQSRootViewComponent2 == null || !oplusQSRootViewComponent2.exitEditMode(true)) {
                    return false;
                }
            } else if (!oplusQSRootViewComponent2.exitAddingMode(true)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.android.systemui.plugins.Plugin
    public void onCreate(Context context, Context context2) {
        super.onCreate(context, context2);
        OplusQSSpecialModeProvider.Companion.getInstance().onCreate(this, context);
        this.sysuiContext = context;
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public View onCreateQSPanelView(ViewGroup viewGroup) throws Resources.NotFoundException {
        OplusQSRootViewComponent qSPanelViewController;
        SeparateQSViewComponent.Factory separateQSViewComponent;
        OplusQSRootViewComponent oplusQSRootViewComponent = null;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onCreateQSPanelView proxy = " + proxy, null, 8);
        OplusSeparateQSPlugin.IStub iStub = proxy;
        if (iStub != null) {
            View viewM = OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.oplus_separate_qs_root_layout, viewGroup, false);
            OplusQSRootView oplusQSRootView = viewM instanceof OplusQSRootView ? (OplusQSRootView) viewM : null;
            this.qsPanelView = oplusQSRootView;
            if (oplusQSRootView != null) {
                SeparateQSComponent separateQSComponent = this.daggerComponent;
                SeparateQSViewComponent separateQSViewComponentCreate = (separateQSComponent == null || (separateQSViewComponent = ((DaggerSeparateQSComponent$SeparateQSComponentImpl) separateQSComponent).getSeparateQSViewComponent()) == null) ? null : ((DaggerSeparateQSComponent$SeparateQSViewComponentFactory) separateQSViewComponent).create(oplusQSRootView);
                if (separateQSViewComponentCreate != null && (qSPanelViewController = separateQSViewComponentCreate.getQSPanelViewController()) != null) {
                    qSPanelViewController.init();
                    qSPanelViewController.getCellAreaProvider().getCellAreaConfig().bindStub(iStub);
                    qSPanelViewController.collapseQSPanelWithoutAnimate(false, null);
                    oplusQSRootViewComponent = qSPanelViewController;
                }
                this.qsPanelViewController = oplusQSRootViewComponent;
            }
            iStub.registerScenarioAnimationCallback();
            OplusQSRootView oplusQSRootView2 = this.qsPanelView;
            if (oplusQSRootView2 != null) {
                OplusSeparateQSPluginImpl$onCreateQSPanelView$1$2 oplusSeparateQSPluginImpl$onCreateQSPanelView$1$2 = new OplusSeparateQSPluginImpl$onCreateQSPanelView$1$2();
                oplusSeparateQSPluginImpl$onCreateQSPanelView$1$2.this$0 = this;
                VarHandle.storeStoreFence();
                oplusQSRootView2.addOnAttachStateChangeListener(oplusSeparateQSPluginImpl$onCreateQSPanelView$1$2);
            }
        }
        return this.qsPanelView;
    }

    @Override // com.android.systemui.plugins.Plugin
    public final void onDestroy() {
        super.onDestroy();
        OplusSeparateTileNameState.Companion.getInstance().onDestroy();
        OplusQSSpecialModeProvider.Companion.getInstance().onDestroy();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        QSThreadUtil.runOnWorkThread(anonymousClass1);
        Iterator<T> it = this.startables.iterator();
        while (it.hasNext()) {
            ((SepQSPipelineCoreStartable) ((CoreStartable) it.next())).destroy();
        }
        this.startables.clear();
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            oplusQSRootViewComponent.onDestroy();
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void onInputFocusTransfer(boolean z, boolean z2, float f) throws Resources.NotFoundException {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (z) {
            if (oplusQSRootViewComponent != null) {
                oplusQSRootViewComponent.startWaitingForExpandGesture();
            }
        } else if (oplusQSRootViewComponent != null) {
            LogUtil.i$default(LogUtil.TAG_QS, "OplusQSRootViewComponent", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("stopWaitingForExpandGesture cancel=", " expectingSynthesizedDown=", z2, oplusQSRootViewComponent.expectingSynthesizedDown), null, 8);
            if (oplusQSRootViewComponent.expectingSynthesizedDown) {
                oplusQSRootViewComponent.expectingSynthesizedDown = false;
                if (z2) {
                    oplusQSRootViewComponent.collapseQSPanelWithoutAnimate(true, null);
                } else {
                    oplusQSRootViewComponent.expandQSPanel(false);
                }
                oplusQSRootViewComponent.onTrackingStopped$1(!z2);
            }
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void onSeparateModeChange(boolean z) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("separate mode change: ", z), null, 8);
        RunnableC21341 runnableC21341 = new RunnableC21341();
        runnableC21341.$isSeparateMode = z;
        runnableC21341.this$0 = this;
        VarHandle.storeStoreFence();
        QSThreadUtil.runOnWorkThread(runnableC21341);
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void onSystemIconScaleChanged(float f) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            oplusQSRootViewComponent.onSystemIconScaleChanged(f);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void onUserRemoved(int i) {
        Context context = this.sysuiContext;
        if (context != null) {
            OplusSeparateQSPluginImpl$onUserRemoved$1$1 oplusSeparateQSPluginImpl$onUserRemoved$1$1 = new OplusSeparateQSPluginImpl$onUserRemoved$1$1();
            oplusSeparateQSPluginImpl$onUserRemoved$1$1.$it = context;
            oplusSeparateQSPluginImpl$onUserRemoved$1$1.$userId = i;
            VarHandle.storeStoreFence();
            QSThreadUtil.runOnWorkThread(oplusSeparateQSPluginImpl$onUserRemoved$1$1);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void releaseAllSpring() {
        QSPanelAnimatorManager qsPanelAnimatorManager;
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent == null || (qsPanelAnimatorManager = oplusQSRootViewComponent.getQsPanelAnimatorManager()) == null) {
            return;
        }
        qsPanelAnimatorManager.resetSpring();
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public void removeScenarioAnimatorCallback(QSScenarioAnimListener qSScenarioAnimListener) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            oplusQSRootViewComponent.removeScenarioAnimatorCallback(qSScenarioAnimListener);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void restoreTiles() {
        Object next;
        Iterator<T> it = this.startables.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((CoreStartable) next) instanceof SepQSPipelineCoreStartable) {
                    break;
                }
            }
        }
        CoreStartable coreStartable = (CoreStartable) next;
        SepQSPipelineCoreStartable sepQSPipelineCoreStartable = coreStartable instanceof SepQSPipelineCoreStartable ? (SepQSPipelineCoreStartable) coreStartable : null;
        if (sepQSPipelineCoreStartable != null) {
            sepQSPipelineCoreStartable.restoreTiles();
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public void setClipToPaddingForScroll(boolean z) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            oplusQSRootViewComponent.setClipToPaddingForScroll(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void setScreenShotClick() {
        QSPanelExpandFraction.Companion.setScreenShotClick(true);
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public void setTouchAndAnimationDisabled(boolean z) throws Resources.NotFoundException {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        if (oplusQSRootViewComponent != null) {
            oplusQSRootViewComponent.setTouchAndAnimationDisabled(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final void showQSTip() {
    }

    @Override // com.android.systemui.plugins.qs.OplusSeparateQSPlugin
    public final boolean syncBlurFractionFromExternal(float f) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.qsPanelViewController;
        return oplusQSRootViewComponent != null && oplusQSRootViewComponent.syncBlurFractionFromExternal(f);
    }
}
