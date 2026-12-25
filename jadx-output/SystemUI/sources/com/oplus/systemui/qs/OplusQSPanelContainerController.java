package com.oplus.systemui.qs;

import android.graphics.Rect;
import android.util.MathUtils;
import android.view.View;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.qs.ExpandableNode;
import com.android.systemui.qs.QSNode;
import com.android.systemui.util.ViewController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSPanelContainerController extends ViewController implements QSNode {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSPanelContainerController";
    public float mExpansion;
    private final Rect mQsBounds;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSPanelContainerController$onViewAttached$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnLayoutChangeListener {
        public /* synthetic */ OplusQSPanelContainerController this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.this$0.updateQsBounds$1();
        }
    }

    public OplusQSPanelContainerController(OplusQSPanelContainer oplusQSPanelContainer) {
        super(oplusQSPanelContainer);
        this.mQsBounds = new Rect();
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("OplusQSPanelContainerController: ");
        printWriter.println("    mExpansion: " + this.mExpansion);
        printWriter.println("    mCollapseHeight: " + getCollapseHeight());
        printWriter.println("    mExpandHeight: + " + getExpandHeight());
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("    topGap: ", getTopGap(0.0f), printWriter);
        View view = this.mView;
        if (view != null) {
            printWriter.println("    clipBounds: " + ((OplusQSPanelContainer) view).getClipBounds());
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m("    translationY: ", ((OplusQSPanelContainer) this.mView).getTranslationY(), printWriter);
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public View getAnimatorView() {
        OplusQSPanelContainer oplusQSPanelContainer = (OplusQSPanelContainer) this.mView;
        if (oplusQSPanelContainer != null) {
            return oplusQSPanelContainer.getAnimatorView();
        }
        return null;
    }

    @Override // com.android.systemui.qs.QSNode, com.android.systemui.qs.ExpandableNode
    public int getCollapseHeight() {
        return ((OplusQSPanelContainer) this.mView).getCollapseHeight();
    }

    @Override // com.android.systemui.qs.QSNode, com.android.systemui.qs.ExpandableNode
    public int getExpandHeight() {
        return ((OplusQSPanelContainer) this.mView).getExpandHeight();
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ int getFloorCount() {
        return super.getFloorCount();
    }

    @Override // com.android.systemui.qs.ExpandableNode
    public final float getTopGap(float f) {
        return ((OplusQSPanelContainer) this.mView).getTopGap(f);
    }

    @Override // com.android.systemui.qs.QSNode
    public View getView() {
        return this.mView;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        OplusQSPanelContainer oplusQSPanelContainer = (OplusQSPanelContainer) this.mView;
        if (oplusQSPanelContainer != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusQSPanelContainer.addOnLayoutChangeListener(anonymousClass1);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        setListening(false);
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ void setContainer(ExpandableNode.OnStateListener onStateListener) {
        super.setContainer(onStateListener);
    }

    @Override // com.android.systemui.qs.QSNode
    public void setCustomizing(boolean z) {
        ((OplusQSPanelContainer) this.mView).setVisibility(z ? 4 : 0);
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ void setExpanded(boolean z) {
        super.setExpanded(z);
    }

    @Override // com.android.systemui.qs.QSNode
    public void setExpansion(float f) {
        this.mExpansion = f;
        ((OplusQSPanelContainer) this.mView).setExpansion(f);
        updateQsBounds$1();
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ void setListening(boolean z) {
        super.setListening(z);
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ float setTranslationY(float f, int i, Function1 function1) {
        return super.setTranslationY(f, i, function1);
    }

    public final void updateQsBounds$1() {
        OplusQSPanelContainer oplusQSPanelContainer = (OplusQSPanelContainer) this.mView;
        if (this.mExpansion >= 1.0f) {
            oplusQSPanelContainer.updateQSBounds(null);
            return;
        }
        this.mQsBounds.set(0, 0, oplusQSPanelContainer.getWidth(), (int) MathUtils.lerp(getCollapseHeight(), getExpandHeight(), this.mExpansion));
        oplusQSPanelContainer.updateQSBounds(this.mQsBounds);
    }

    @Override // com.android.systemui.qs.QSNode
    public final void updateViewState(float f, float f2) {
        ((OplusQSPanelContainer) this.mView).updateViewState(f, f2);
    }
}
