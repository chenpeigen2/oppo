package com.oplus.systemui.qs.slider;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.systemui.util.ViewController;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.notification.lockscreen.capsule.utils.ViewExpandKtKt;
import com.oplus.systemui.qs.base.springtransition.BoundsTransition;
import com.oplus.systemui.qs.base.springtransition.FadeTransition;
import com.oplus.systemui.qs.base.springtransition.ScaleXYTransition;
import com.oplus.systemui.qs.base.springtransition.SpringTransition;
import com.oplus.systemui.qs.base.springtransition.SpringTransitionManager;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.slider.detail.data.OplusQsSliderDetailTileRepository;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTile;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl;
import com.oplus.systemui.qs.slider.detail.widget.QsDetailTileBaseView;
import com.oplus.systemui.qs.slider.detail.widget.SepQsDetailTileView;
import com.oplus.systemui.qs.slider.detail.widget.StdQsDetailTileView;
import com.oplus.systemui.qs.slider.temporarilytips.OplusQsDetailClickTileManager;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusQsDetailTilesContainerController extends ViewController implements IOplusQsDetailTilesContainerController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsDetailTilesContainerController";
    private static final String TRANSITION_NAME = "tile_changed";
    private OplusQsDetailClickTileManager clickTileManager;
    private final ArrayList<QsDetailTile> detailTiles;
    private final Lazy manager$delegate;
    private final OplusQsSliderDetailTileRepository sliderDetailTileRepository;
    private final Spring springConfig;
    private final RelativeLayout temporarilyTipsContainer;
    public final int temporarilyTipsMaxLine;
    private final SpringTransition transition;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQsDetailTilesContainerController(OplusQsDetailTilesContainer oplusQsDetailTilesContainer, RelativeLayout relativeLayout, int i, OplusQsSliderDetailTileRepository oplusQsSliderDetailTileRepository) {
        super(oplusQsDetailTilesContainer);
        this.temporarilyTipsContainer = relativeLayout;
        this.temporarilyTipsMaxLine = i;
        this.sliderDetailTileRepository = oplusQsSliderDetailTileRepository;
        this.springConfig = OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, OliveLinkConnector.SEP_QS_SERVER_NAME, "开关个数变化动画", 0.2f, 0.2f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
        this.detailTiles = new ArrayList<>();
        OplusQsDetailTilesContainerController$$ExternalSyntheticLambda0 oplusQsDetailTilesContainerController$$ExternalSyntheticLambda0 = new OplusQsDetailTilesContainerController$$ExternalSyntheticLambda0();
        oplusQsDetailTilesContainerController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.manager$delegate = LazyKt__LazyJVMKt.lazy(oplusQsDetailTilesContainerController$$ExternalSyntheticLambda0);
        this.transition = new SpringTransition() { // from class: com.oplus.systemui.qs.slider.OplusQsDetailTilesContainerController$createSpringTransition$1
            {
                super("tile_changed");
            }

            @Override // com.oplus.systemui.qs.base.springtransition.SpringTransition
            public final COUISpringAnimation createSpringAnimation() {
                COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
                COUISpringForce cOUISpringForce = new COUISpringForce();
                OplusQsDetailTilesContainerController oplusQsDetailTilesContainerController = this.this$0;
                cOUISpringForce.setBounce(oplusQsDetailTilesContainerController.springConfig.bounce());
                cOUISpringForce.setResponse(oplusQsDetailTilesContainerController.springConfig.response());
                cOUISpringAnimation.setMinimumVisibleChange(0.002f);
                cOUISpringAnimation.setSpring(cOUISpringForce);
                cOUISpringAnimation.setStartVelocity(oplusQsDetailTilesContainerController.springConfig.velocity());
                cOUISpringAnimation.setStartValue(0.0f);
                return cOUISpringAnimation;
            }
        };
    }

    public static final void access$handleClickTileStateChanged(OplusQsDetailTilesContainerController oplusQsDetailTilesContainerController, QsDetailTileImpl qsDetailTileImpl, QSTile.State state) {
        if (qsDetailTileImpl.getClickTipsType() == 0) {
            return;
        }
        if (state == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusQsDetailTilesContainerController-->handleClickTileStateChanged: state null");
                return;
            }
            return;
        }
        int clickTipsType = qsDetailTileImpl.getClickTipsType();
        OplusQsDetailClickTileManager oplusQsDetailClickTileManager = oplusQsDetailTilesContainerController.clickTileManager;
        if (clickTipsType == 2) {
            if (oplusQsDetailClickTileManager != null) {
                oplusQsDetailClickTileManager.onClickTileSegmentStateChange(state);
            }
        } else if (oplusQsDetailClickTileManager != null) {
            oplusQsDetailClickTileManager.onClickTileSwitchStateChange(state);
        }
    }

    private final SpringTransitionManager getManager() {
        return (SpringTransitionManager) this.manager$delegate.getValue();
    }

    @Override // com.android.systemui.util.ViewController
    public final void destroy() {
        super.destroy();
        for (View view : ConvenienceExtensionsKt.getChildren((ViewGroup) this.mView)) {
            QsDetailTileBaseView qsDetailTileBaseView = view instanceof QsDetailTileBaseView ? (QsDetailTileBaseView) view : null;
            if (qsDetailTileBaseView != null) {
                qsDetailTileBaseView.setClickTileListener(null);
            }
        }
        OplusQsDetailClickTileManager oplusQsDetailClickTileManager = this.clickTileManager;
        if (oplusQsDetailClickTileManager != null) {
            oplusQsDetailClickTileManager.destroy();
        }
        this.clickTileManager = null;
        this.detailTiles.clear();
    }

    public final ArrayList<QsDetailTile> getDetailTiles() {
        return this.detailTiles;
    }

    public final OplusQsSliderDetailTileRepository getSliderDetailTileRepository() {
        return this.sliderDetailTileRepository;
    }

    public final ArrayList<QsDetailTile> getTiles() {
        ArrayList<QsDetailTile> arrayList = new ArrayList<>();
        List list = (List) this.sliderDetailTileRepository.getTiles().getValue();
        if (list.size() <= 3) {
            arrayList.addAll(list);
            return arrayList;
        }
        arrayList.addAll(list.subList(0, 3));
        return arrayList;
    }

    public void handleClickTile(QsDetailTile qsDetailTile, QSTile.State state) {
        if (qsDetailTile.getClickTipsType() == 0) {
            return;
        }
        if (state == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusQsDetailTilesContainerController-->handleClickTile: state null");
                return;
            }
            return;
        }
        OplusQsDetailClickTileManager oplusQsDetailClickTileManager = this.clickTileManager;
        if (oplusQsDetailClickTileManager != null) {
            oplusQsDetailClickTileManager.onClickTile(state);
        }
    }

    @Override // com.oplus.systemui.qs.slider.IOplusQsDetailTilesContainerController
    public List<Integer> locationLayout(int i) {
        return ((OplusQsDetailTilesContainer) this.mView).locationLayout(i);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        RelativeLayout relativeLayout = this.temporarilyTipsContainer;
        if (relativeLayout != null) {
            this.clickTileManager = new OplusQsDetailClickTileManager(relativeLayout, this.temporarilyTipsMaxLine);
        }
        ArrayList arrayList = new ArrayList();
        IntIterator it = RangesKt___RangesKt.until(0, 3).iterator();
        while (it.hasNext()) {
            it.nextInt();
            LinearLayout sepQsDetailTileView = QsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS() ? new SepQsDetailTileView(getContext(), null) : new StdQsDetailTileView(getContext(), null);
            sepQsDetailTileView.setVisibility(8);
            arrayList.add(sepQsDetailTileView);
            ((OplusQsDetailTilesContainer) this.mView).addView(sepQsDetailTileView);
        }
        this.detailTiles.clear();
        this.detailTiles.addAll(getTiles());
        setTiles();
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewAttached() {
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
    }

    public final void setTiles() {
        List<Integer> listLocationLayout = locationLayout(this.detailTiles.size());
        int size = this.detailTiles.size();
        for (int i = 0; i < size; i++) {
            QsDetailTileBaseView qsDetailTileBaseView = (QsDetailTileBaseView) ((OplusQsDetailTilesContainer) this.mView).getChildAt(i);
            QsDetailTileImpl qsDetailTileImpl = (QsDetailTileImpl) this.detailTiles.get(i);
            qsDetailTileImpl.removeCallbacks();
            qsDetailTileImpl.setListening(true);
            qsDetailTileBaseView.init(qsDetailTileImpl);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qsDetailTileBaseView.getLayoutParams();
            if (((OplusQsDetailTilesContainer) this.mView).getLocationHelper().isLandscapeLayout) {
                layoutParams.topMargin = listLocationLayout.get(i).intValue();
            } else {
                layoutParams.setMarginStart(listLocationLayout.get(i).intValue());
            }
            qsDetailTileBaseView.setLayoutParams(layoutParams);
            qsDetailTileBaseView.setVisibility(0);
            OplusQsDetailTilesContainerController$setTileClickListener$1 oplusQsDetailTilesContainerController$setTileClickListener$1 = new OplusQsDetailTilesContainerController$setTileClickListener$1();
            oplusQsDetailTilesContainerController$setTileClickListener$1.this$0 = this;
            oplusQsDetailTilesContainerController$setTileClickListener$1.$tile = qsDetailTileImpl;
            VarHandle.storeStoreFence();
            qsDetailTileBaseView.setClickTileListener(oplusQsDetailTilesContainerController$setTileClickListener$1);
        }
    }

    public final void setTilesChanged(int i) {
        List<Integer> listLocationLayout = locationLayout(this.detailTiles.size());
        getManager().cancelTransition();
        int size = this.detailTiles.size();
        if (i <= 0) {
            size += Math.abs(i);
        }
        for (int i2 = 0; i2 < size; i2++) {
            QsDetailTileBaseView qsDetailTileBaseView = (QsDetailTileBaseView) ((OplusQsDetailTilesContainer) this.mView).getChildAt(i2);
            if (i2 < this.detailTiles.size()) {
                QsDetailTileImpl qsDetailTileImpl = (QsDetailTileImpl) this.detailTiles.get(i2);
                qsDetailTileImpl.removeCallbacks();
                qsDetailTileImpl.setListening(true);
                qsDetailTileBaseView.init(qsDetailTileImpl);
                OplusQsDetailTilesContainerController$setTileClickListener$1 oplusQsDetailTilesContainerController$setTileClickListener$1 = new OplusQsDetailTilesContainerController$setTileClickListener$1();
                oplusQsDetailTilesContainerController$setTileClickListener$1.this$0 = this;
                oplusQsDetailTilesContainerController$setTileClickListener$1.$tile = qsDetailTileImpl;
                VarHandle.storeStoreFence();
                qsDetailTileBaseView.setClickTileListener(oplusQsDetailTilesContainerController$setTileClickListener$1);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qsDetailTileBaseView.getLayoutParams();
                if (((OplusQsDetailTilesContainer) this.mView).getLocationHelper().isLandscapeLayout) {
                    layoutParams.topMargin = listLocationLayout.get(i2).intValue();
                } else {
                    layoutParams.setMarginStart(listLocationLayout.get(i2).intValue());
                }
                qsDetailTileBaseView.setLayoutParams(layoutParams);
            }
            View bgContainer = qsDetailTileBaseView.getBgContainer();
            ArrayList<QsDetailTile> arrayList = this.detailTiles;
            if (i <= 0) {
                int size2 = arrayList.size();
                SpringTransition springTransition = this.transition;
                if (i2 < size2) {
                    springTransition.addTargetProperty(new BoundsTransition(qsDetailTileBaseView));
                } else {
                    springTransition.addTargetProperty(new FadeTransition(qsDetailTileBaseView));
                    this.transition.addTargetProperty(new ScaleXYTransition(bgContainer));
                }
            } else if (i2 < arrayList.size() - i) {
                this.transition.addTargetProperty(new BoundsTransition(qsDetailTileBaseView));
            } else {
                qsDetailTileBaseView.setVisibility(4);
                ViewExpandKtKt.setScaleXY(bgContainer, 0.8f, 0.8f);
                this.transition.addTargetProperty(new FadeTransition(qsDetailTileBaseView));
                this.transition.addTargetProperty(new ScaleXYTransition(bgContainer));
            }
        }
        getManager().addTransition(this.transition);
        SpringTransitionManager manager = getManager();
        Set<SpringTransition> transitions = getManager().getTransitions();
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(transitions, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Object obj : transitions) {
            linkedHashMap.put(obj, new Pair(Float.valueOf(0.0f), Float.valueOf(1.0f)));
        }
        manager.beginDelayedTransition(linkedHashMap);
        ArrayList<QsDetailTile> arrayList2 = this.detailTiles;
        if (i <= 0) {
            for (int size3 = arrayList2.size(); size3 < size; size3++) {
                QsDetailTileBaseView qsDetailTileBaseView2 = (QsDetailTileBaseView) ((OplusQsDetailTilesContainer) this.mView).getChildAt(size3);
                qsDetailTileBaseView2.setVisibility(4);
                ViewExpandKtKt.setScaleXY(qsDetailTileBaseView2.getBgContainer(), 0.8f, 0.8f);
            }
            return;
        }
        int size4 = this.detailTiles.size();
        for (int size5 = arrayList2.size() - i; size5 < size4; size5++) {
            QsDetailTileBaseView qsDetailTileBaseView3 = (QsDetailTileBaseView) ((OplusQsDetailTilesContainer) this.mView).getChildAt(size5);
            qsDetailTileBaseView3.setVisibility(0);
            ViewExpandKtKt.setScaleXY(qsDetailTileBaseView3.getBgContainer(), 1.0f, 1.0f);
        }
    }
}
