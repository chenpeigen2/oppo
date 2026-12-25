package com.oplus.systemui.media.output.page;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.qs.base.springtransition.BoundsTransition;
import com.oplus.systemui.qs.base.springtransition.FadeTransition;
import com.oplus.systemui.qs.base.springtransition.SpringTransition;
import com.oplus.systemui.qs.base.springtransition.SpringTransitionManager;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Spring;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPageManager {
    public static final Companion Companion = new Companion();
    private static final String TRANSITION_NAME = "view_change";
    private final ViewGroup container;
    private final Lazy manager$delegate;
    private OnPageChangedListener pageChangedListener;
    private final Stack<IOplusPage> pages = new Stack<>();
    private final Lazy rootBoundsTransition$delegate;
    private final View rootView;
    private final Spring springConfig;
    private final Lazy transition$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnPageChangedListener {
        void onPageChanged(Object obj, Object obj2);
    }

    public static SpringTransitionManager $r8$lambda$BZ6bBcJahd7Bw6BYJsDIVVB0GZw(OplusPageManager oplusPageManager) {
        View view = oplusPageManager.rootView;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            viewGroup = oplusPageManager.container;
        }
        SpringTransitionManager springTransitionManager = new SpringTransitionManager(viewGroup);
        springTransitionManager.addTransition(oplusPageManager.getTransition());
        return springTransitionManager;
    }

    public static Unit $r8$lambda$Hnkf9zMeSvEhcNodK7MhAObtL4Q(OplusPageManager oplusPageManager, View view) {
        oplusPageManager.container.removeView(view);
        return Unit.INSTANCE;
    }

    public static BoundsTransition $r8$lambda$o7hmY2DheLOKtMgDsnTQdj2IGtg(OplusPageManager oplusPageManager) {
        View view = oplusPageManager.rootView;
        if (view != null) {
            return new BoundsTransition(view);
        }
        return null;
    }

    public static Unit $r8$lambda$sUTyqThy4pVo5sPECySodpAWz1U(OplusPageManager oplusPageManager, View view, View view2) {
        oplusPageManager.container.removeView(view);
        view.setVisibility(8);
        view2.setVisibility(0);
        return Unit.INSTANCE;
    }

    public OplusPageManager(ViewGroup viewGroup, View view) {
        this.container = viewGroup;
        this.rootView = view;
        OplusPageManager$$ExternalSyntheticLambda1 oplusPageManager$$ExternalSyntheticLambda1 = new OplusPageManager$$ExternalSyntheticLambda1(0);
        oplusPageManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.transition$delegate = LazyKt__LazyJVMKt.lazy(oplusPageManager$$ExternalSyntheticLambda1);
        OplusPageManager$$ExternalSyntheticLambda1 oplusPageManager$$ExternalSyntheticLambda12 = new OplusPageManager$$ExternalSyntheticLambda1(1);
        oplusPageManager$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.rootBoundsTransition$delegate = LazyKt__LazyJVMKt.lazy(oplusPageManager$$ExternalSyntheticLambda12);
        OplusPageManager$$ExternalSyntheticLambda1 oplusPageManager$$ExternalSyntheticLambda13 = new OplusPageManager$$ExternalSyntheticLambda1(2);
        oplusPageManager$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        this.manager$delegate = LazyKt__LazyJVMKt.lazy(oplusPageManager$$ExternalSyntheticLambda13);
        this.springConfig = OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, OliveLinkConnector.SEP_QS_SERVER_NAME, "页面切换动画", 0.0f, 0.3f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
    }

    private final SpringTransitionManager getManager() {
        return (SpringTransitionManager) this.manager$delegate.getValue();
    }

    private final BoundsTransition getRootBoundsTransition() {
        return (BoundsTransition) this.rootBoundsTransition$delegate.getValue();
    }

    private final SpringTransition getTransition() {
        return (SpringTransition) this.transition$delegate.getValue();
    }

    public final void addPage(IOplusPage iOplusPage) {
        View view = this.pages.isEmpty() ? null : this.pages.peek().getView();
        View view2 = iOplusPage.getView();
        IOplusPage iOplusPageCurPage = curPage();
        this.pages.push(iOplusPage);
        OnPageChangedListener onPageChangedListener = this.pageChangedListener;
        if (onPageChangedListener != null) {
            onPageChangedListener.onPageChanged(iOplusPageCurPage, iOplusPage);
        }
        this.container.addView(view2);
        iOplusPage.onShow();
        if (view != null) {
            OplusPageManager$$ExternalSyntheticLambda4 oplusPageManager$$ExternalSyntheticLambda4 = new OplusPageManager$$ExternalSyntheticLambda4(1);
            oplusPageManager$$ExternalSyntheticLambda4.f$1 = view;
            oplusPageManager$$ExternalSyntheticLambda4.f$0 = view2;
            VarHandle.storeStoreFence();
            showAnimation(view, view2, oplusPageManager$$ExternalSyntheticLambda4);
        }
    }

    public final void back() {
        if (this.pages.isEmpty()) {
            return;
        }
        this.pages.peek().onBack();
        removePage(null, false);
    }

    public final Context context() {
        return this.container.getContext();
    }

    public final IOplusPage curPage() {
        if (this.pages.isEmpty()) {
            return null;
        }
        return this.pages.peek();
    }

    public final void dismiss() {
        Iterator<T> it = this.pages.iterator();
        while (it.hasNext()) {
            ((IOplusPage) it.next()).onDismiss();
        }
    }

    public final OnPageChangedListener getPageChangedListener() {
        return this.pageChangedListener;
    }

    public final boolean isRunning() {
        return getManager().isRunning();
    }

    public final int pageSize() {
        return this.pages.size();
    }

    public final void removePage(IOplusPage iOplusPage, boolean z) {
        if (this.pages.isEmpty()) {
            return;
        }
        IOplusPage iOplusPagePeek = this.pages.peek();
        if (iOplusPage == null || iOplusPage.equals(iOplusPagePeek)) {
            this.pages.pop();
            IOplusPage iOplusPageCurPage = curPage();
            OnPageChangedListener onPageChangedListener = this.pageChangedListener;
            if (onPageChangedListener != null) {
                onPageChangedListener.onPageChanged(iOplusPagePeek, iOplusPageCurPage);
            }
            View view = iOplusPagePeek.getView();
            iOplusPagePeek.onDismiss();
            OplusPageManager$$ExternalSyntheticLambda4 oplusPageManager$$ExternalSyntheticLambda4 = new OplusPageManager$$ExternalSyntheticLambda4(0);
            oplusPageManager$$ExternalSyntheticLambda4.f$0 = this;
            oplusPageManager$$ExternalSyntheticLambda4.f$1 = view;
            VarHandle.storeStoreFence();
            if (this.pages.isEmpty()) {
                if (z) {
                    oplusPageManager$$ExternalSyntheticLambda4.invoke();
                }
            } else {
                View view2 = this.pages.peek().getView();
                OplusPageManager$$ExternalSyntheticLambda1 oplusPageManager$$ExternalSyntheticLambda1 = new OplusPageManager$$ExternalSyntheticLambda1(3);
                oplusPageManager$$ExternalSyntheticLambda1.f$0 = oplusPageManager$$ExternalSyntheticLambda4;
                VarHandle.storeStoreFence();
                showAnimation(view, view2, oplusPageManager$$ExternalSyntheticLambda1);
            }
        }
    }

    public final void setPageChangedListener(OnPageChangedListener onPageChangedListener) {
        this.pageChangedListener = onPageChangedListener;
    }

    public final void showAnimation(View view, View view2, Function0 function0) {
        view.setVisibility(0);
        view2.setVisibility(8);
        getManager().cancelTransition();
        OplusPageManager$showAnimation$1$listener$1 oplusPageManager$showAnimation$1$listener$1 = new OplusPageManager$showAnimation$1$listener$1();
        oplusPageManager$showAnimation$1$listener$1.$it = function0;
        VarHandle.storeStoreFence();
        getTransition().addOnEndListener(oplusPageManager$showAnimation$1$listener$1);
        getTransition().addTargetProperty(new FadeTransition(view));
        getTransition().addTargetProperty(new FadeTransition(view2));
        BoundsTransition rootBoundsTransition = getRootBoundsTransition();
        if (rootBoundsTransition != null) {
            getTransition().addTargetProperty(rootBoundsTransition);
        }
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
        view.setVisibility(8);
        view2.setVisibility(0);
    }

    public final void switchPage(IOplusPage iOplusPage) {
        if (this.pages.isEmpty()) {
            addPage(iOplusPage);
            return;
        }
        IOplusPage iOplusPagePop = this.pages.pop();
        View view = iOplusPagePop.getView();
        View view2 = iOplusPage.getView();
        this.pages.push(iOplusPage);
        OnPageChangedListener onPageChangedListener = this.pageChangedListener;
        if (onPageChangedListener != null) {
            onPageChangedListener.onPageChanged(iOplusPagePop, iOplusPage);
        }
        this.container.addView(view2);
        iOplusPage.onShow();
        iOplusPagePop.onDismiss();
        OplusPageManager$$ExternalSyntheticLambda0 oplusPageManager$$ExternalSyntheticLambda0 = new OplusPageManager$$ExternalSyntheticLambda0();
        oplusPageManager$$ExternalSyntheticLambda0.f$0 = this;
        oplusPageManager$$ExternalSyntheticLambda0.f$1 = view;
        oplusPageManager$$ExternalSyntheticLambda0.f$2 = view2;
        VarHandle.storeStoreFence();
        showAnimation(view, view2, oplusPageManager$$ExternalSyntheticLambda0);
    }
}
