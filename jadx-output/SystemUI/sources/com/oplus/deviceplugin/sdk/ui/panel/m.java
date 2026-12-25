package com.oplus.deviceplugin.sdk.ui.panel;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.IHostAbility;
import com.android.systemui.plugins.qs.SpanSizeInPlugin;
import com.oplus.deviceplugin.sdk.entity.PanelInfo;
import com.oplus.deviceplugin.sdk.entity.PanelState;
import com.oplus.deviceplugin.sdk.port.IPanelLifeCycle;
import com.oplus.deviceplugin.sdk.presenter.i;
import com.oplus.deviceplugin.sdk.utils.MaterialStateHelper;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class m extends FrameLayout implements IPanelLifeCycle {
    public static boolean A = false;
    public static boolean B = true;
    public static PanelState C = null;
    public static IHostAbility D = null;
    public static boolean E = true;
    public Context a;
    public com.oplus.deviceplugin.sdk.presenter.l b;
    public com.oplus.deviceplugin.sdk.ui.adapter.g c;
    public IHostAbility d;
    public View e;
    public RecyclerView f;
    public com.oplus.deviceplugin.sdk.ui.adapter.d g;
    public ArrayList h;
    public int i;
    public List j;
    public SharedPreferences k;
    public PanelInfo l;
    public List m;
    public List n;
    public int o;
    public volatile SpanSizeInPlugin p;
    public ViewGroup q;
    public IHostAbility r;
    public SpanSizeInPlugin s;
    public View t;
    public PanelState u;
    public boolean v;
    public boolean w;
    public com.oplus.deviceplugin.sdk.ui.view.separatecardview.d x;
    public j y;
    public m$$ExternalSyntheticLambda0 z;

    /* JADX WARN: Removed duplicated region for block: B:102:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0267 A[ADDED_TO_REGION, LOOP:5: B:108:0x0267->B:113:0x027c, LOOP_START, PHI: r8 r13 r18
  0x0267: PHI (r8v14 int) = (r8v7 int), (r8v15 int) binds: [B:107:0x0265, B:113:0x027c] A[DONT_GENERATE, DONT_INLINE]
  0x0267: PHI (r13v6 int) = (r13v3 int), (r13v9 int) binds: [B:107:0x0265, B:113:0x027c] A[DONT_GENERATE, DONT_INLINE]
  0x0267: PHI (r18v2 char) = (r18v1 char), (r18v5 char) binds: [B:107:0x0265, B:113:0x027c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x023f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0222 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x024f A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(com.oplus.deviceplugin.sdk.ui.panel.m r21, java.util.List r22, com.android.systemui.plugins.qs.IHostAbility r23, com.android.systemui.plugins.qs.SpanSizeInPlugin r24) {
        /*
            Method dump skipped, instructions count: 906
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.ui.panel.m.a(com.oplus.deviceplugin.sdk.ui.panel.m, java.util.List, com.android.systemui.plugins.qs.IHostAbility, com.android.systemui.plugins.qs.SpanSizeInPlugin):void");
    }

    private final void setAllValidSize(int i) {
        IntRange intRange = new IntRange(1, i, 1);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
        IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            arrayList.add(new SpanSizeInPlugin(4, it.nextInt()));
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        this.j = mutableList;
        PluginLog.INSTANCE.i("FixedSeparateModelPanel", "setAllValidSize spanSizeInPluginList = " + mutableList);
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public List<SpanSizeInPlugin> getAllValidSize() {
        return this.j;
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final View getAnimatorView(int i) {
        ArrayList arrayList;
        if (this.g != null) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.f.findViewHolderForAdapterPosition(i);
            com.oplus.deviceplugin.sdk.ui.adapter.b bVar = viewHolderFindViewHolderForAdapterPosition instanceof com.oplus.deviceplugin.sdk.ui.adapter.b ? (com.oplus.deviceplugin.sdk.ui.adapter.b) viewHolderFindViewHolderForAdapterPosition : null;
            com.oplus.deviceplugin.sdk.ui.adapter.d dVar = this.g;
            if (dVar == null) {
                dVar = null;
            }
            dVar.getClass();
            if (bVar != null && (arrayList = bVar.b) != null) {
                return (View) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            }
        }
        return null;
    }

    public final PanelState getMLastPanelState() {
        return this.u;
    }

    public final boolean getMaterialBlurEnable() {
        return this.w;
    }

    public final boolean getMaterialStrokeEnable() {
        return this.v;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        PluginLog.INSTANCE.d("FixedSeparateModelPanel", "onConfigurationChanged");
        com.oplus.deviceplugin.sdk.ui.adapter.d dVar = this.g;
        if (dVar != null) {
            IHostAbility iHostAbility = this.d;
            if (dVar.e != iHostAbility) {
                dVar.e = iHostAbility;
                dVar.notifyItemRangeChanged(0, dVar.a.size());
            }
            com.oplus.deviceplugin.sdk.ui.adapter.d dVar2 = this.g;
            if (dVar2 == null) {
                dVar2 = null;
            }
            dVar2.a$2();
            com.oplus.deviceplugin.sdk.ui.adapter.d dVar3 = this.g;
            (dVar3 != null ? dVar3 : null).notifyDataSetChanged();
        }
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onCreate() {
        PluginLog.INSTANCE.i("FixedSeparateModelPanel", "onCreate, hashCode=" + hashCode());
        this.v = PlatformUtils.isBlurStrokeEnable(getContext());
        this.w = PlatformUtils.isEffectiveMaterialBlurEnable(getContext());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.a);
        setClipChildren(false);
        setClipToPadding(false);
        this.f.setAccessibilityDelegate(new k());
        this.f.setLayoutManager(linearLayoutManager);
        com.oplus.deviceplugin.sdk.presenter.l lVar = this.b;
        lVar.h = this.y;
        BuildersKt.launch$default(lVar.d, null, null, new com.oplus.deviceplugin.sdk.presenter.g(lVar, null), 3);
        MaterialStateHelper.INSTANCE.addOnSpotLightStateChangedListener(this.z);
        this.f.setNestedScrollingEnabled(false);
        RecyclerView recyclerView = this.f;
        m$$ExternalSyntheticLambda1 m__externalsyntheticlambda1 = new m$$ExternalSyntheticLambda1();
        m__externalsyntheticlambda1.f$0 = this;
        VarHandle.storeStoreFence();
        recyclerView.setOnTouchListener(m__externalsyntheticlambda1);
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final View onCreatePanel(ViewGroup viewGroup, IHostAbility iHostAbility, SpanSizeInPlugin spanSizeInPlugin) {
        PluginLog pluginLog = PluginLog.INSTANCE;
        int width = viewGroup.getWidth();
        int height = viewGroup.getHeight();
        boolean clipChildren = getClipChildren();
        boolean clipToPadding = getClipToPadding();
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onCreatePanel: width=", width, height, ", height=", " this.clipChildren = ");
        KeyguardLogger$$ExternalSyntheticOutline0.m(" this.clipToPadding = ", "spanSize = ", sbM, clipChildren, clipToPadding);
        sbM.append(spanSizeInPlugin);
        pluginLog.i("FixedSeparateModelPanel", sbM.toString());
        setClipChildren(false);
        setClipToPadding(false);
        viewGroup.addView(this.e, new FrameLayout.LayoutParams(-1, -2));
        D = iHostAbility;
        this.q = viewGroup;
        int i = (spanSizeInPlugin.getColSpan() == 2 && spanSizeInPlugin.getRowSpan() == 1) ? 1 : 3;
        pluginLog.i("FixedSeparateModelPanel", "onCreatePanel setRequestedPanelDeviceCount spanSize=" + spanSizeInPlugin + " count=" + i);
        this.b.a(i);
        synchronized (this) {
            this.p = spanSizeInPlugin;
        }
        this.s = spanSizeInPlugin;
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new l(this, this.b.b(), spanSizeInPlugin, iHostAbility, null), 3);
        if (!Intrinsics.areEqual(this.l, this.b.b())) {
            this.l = this.b.b();
        }
        this.b.b(1);
        if (viewGroup.getChildCount() > 0) {
            this.t = ViewGroupKt.get(viewGroup, 0);
        }
        this.q = viewGroup;
        this.r = iHostAbility;
        return this.e;
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onCtrCenterHide() {
        PluginLog.INSTANCE.i("FixedSeparateModelPanel", "onCtrCenterHide");
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onCtrCenterShow() throws Resources.NotFoundException {
        PluginLog.INSTANCE.i("FixedSeparateModelPanel", "onCtrCenterShow");
        boolean zIsBlurStrokeEnable = PlatformUtils.isBlurStrokeEnable(getContext());
        boolean zIsEffectiveMaterialBlurEnable = PlatformUtils.isEffectiveMaterialBlurEnable(getContext());
        com.oplus.deviceplugin.sdk.ui.adapter.d dVar = this.g;
        if (dVar != null && (zIsBlurStrokeEnable != this.v || zIsEffectiveMaterialBlurEnable != this.w)) {
            dVar.a$2();
        }
        this.v = zIsBlurStrokeEnable;
        this.w = zIsEffectiveMaterialBlurEnable;
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onDestroy() {
        PluginLog.INSTANCE.i("FixedSeparateModelPanel", "onDestroy");
        this.q = null;
        this.r = null;
        this.s = null;
        MaterialStateHelper.INSTANCE.removeOnSpotLightStateChangedListener(this.z);
        com.oplus.deviceplugin.sdk.presenter.l lVar = this.b;
        lVar.getClass();
        lVar.h = null;
        com.oplus.deviceplugin.sdk.presenter.l lVar2 = this.b;
        BuildersKt.launch$default(lVar2.d, null, null, new i(lVar2, null), 3);
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onDeviceTitleSwitch(IHostAbility iHostAbility) {
        IHostAbility.LayoutConstraint layoutInfo;
        IHostAbility.LayoutConstraint layoutInfo2;
        Boolean boolValueOf = null;
        PluginLog.INSTANCE.i("FixedSeparateModelPanel", "onDeviceTitleSwitch  hostAbility = " + ((iHostAbility == null || (layoutInfo2 = iHostAbility.getLayoutInfo(new SpanSizeInPlugin(1, 1))) == null) ? null : Boolean.valueOf(layoutInfo2.getWithLabelView())));
        if (iHostAbility != null && (layoutInfo = iHostAbility.getLayoutInfo(new SpanSizeInPlugin(1, 1))) != null) {
            boolValueOf = Boolean.valueOf(layoutInfo.getWithLabelView());
        }
        if (boolValueOf != null) {
            this.k.edit().putBoolean("IsOldWithLabelView", boolValueOf.booleanValue()).apply();
        }
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onEnterEditMode() throws Resources.NotFoundException {
        PlatformUtils.setEditMode(true);
        PluginLog.INSTANCE.i("FixedSeparateModelPanel", "onEnterEditMode");
        if (this.g != null) {
            if (PlatformUtils.isEditModeGlobalThemeApplied(getResources())) {
                com.oplus.deviceplugin.sdk.ui.adapter.d dVar = this.g;
                (dVar != null ? dVar : null).a$2();
            } else {
                SpanSizeInPlugin spanSizeInPlugin = this.p;
                if (spanSizeInPlugin != null) {
                    BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new l(this, this.l, spanSizeInPlugin, this.d, null), 3);
                }
            }
        }
        A = true;
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onExitEditMode() throws Resources.NotFoundException {
        PluginLog.INSTANCE.i("FixedSeparateModelPanel", "onExitEditMode");
        PlatformUtils.setEditMode(false);
        if (this.g != null) {
            if (PlatformUtils.isEditModeGlobalThemeApplied(getResources())) {
                com.oplus.deviceplugin.sdk.ui.adapter.d dVar = this.g;
                (dVar != null ? dVar : null).a$2();
            } else {
                SpanSizeInPlugin spanSizeInPlugin = this.p;
                if (spanSizeInPlugin != null) {
                    BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new l(this, this.l, spanSizeInPlugin, this.d, null), 3);
                }
            }
        }
        A = false;
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onLayoutChanged(IHostAbility iHostAbility) {
        PluginLog.INSTANCE.d("FixedSeparateModelPanel", "onLayoutChanged hostAbility = " + iHostAbility);
        D = iHostAbility;
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onPause() {
        PluginLog.INSTANCE.i("FixedSeparateModelPanel", "onPause");
        com.oplus.deviceplugin.sdk.presenter.l lVar = this.b;
        BuildersKt.launch$default(lVar.d, null, null, new com.oplus.deviceplugin.sdk.presenter.h(lVar, null), 3);
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onResume() {
        PluginLog.INSTANCE.i("FixedSeparateModelPanel", "onResume");
        com.oplus.deviceplugin.sdk.presenter.l lVar = this.b;
        BuildersKt.launch$default(lVar.d, null, null, new com.oplus.deviceplugin.sdk.presenter.f(lVar, null), 3);
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void setCusTranslationY(int i, float f) {
        com.oplus.deviceplugin.sdk.ui.adapter.d dVar = this.g;
        if (dVar != null) {
            PluginLog.INSTANCE.i("FixedSeparateModelAdapter", "setCusTranslationY rowIndex = " + i + "  value = " + f + " ");
            if (i < 0 || i >= dVar.a.size()) {
                return;
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) dVar.a);
            mutableList.set(i, com.heytap.mydevices.debug.adapter.a.a((com.heytap.mydevices.debug.adapter.a) mutableList.get(i), 0.0f, 0.0f, 0.0f, f, 15));
            dVar.a = mutableList;
            dVar.notifyItemChanged(i);
        }
    }

    public final void setMLastPanelState(PanelState panelState) {
        this.u = panelState;
    }

    public final void setMaterialBlurEnable(boolean z) {
        this.w = z;
    }

    public final void setMaterialStrokeEnable(boolean z) {
        this.v = z;
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public void setNewSize(SpanSizeInPlugin spanSizeInPlugin) {
        ViewGroup viewGroup = this.q;
        if (viewGroup == null || this.s == null) {
            return;
        }
        PluginLog.INSTANCE.d("FixedSeparateModelPanel", "setNewSize  newSpanSizeInPlugin = " + spanSizeInPlugin + " container.childCount = " + viewGroup.getChildCount());
        if (viewGroup.getChildCount() > 0) {
            for (View view : ViewGroupKt.getChildren(viewGroup)) {
                if (!Intrinsics.areEqual(view, this.t)) {
                    viewGroup.removeView(view);
                    onCreatePanel(viewGroup, this.r, spanSizeInPlugin);
                }
            }
        }
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void updateInnerViewState(int i, float f, float f2, float f3) {
        com.oplus.deviceplugin.sdk.ui.adapter.d dVar = this.g;
        if (dVar == null || i < 0 || i >= dVar.a.size()) {
            return;
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) dVar.a);
        mutableList.set(i, com.heytap.mydevices.debug.adapter.a.a((com.heytap.mydevices.debug.adapter.a) mutableList.get(i), f, f2, f3, 0.0f, 17));
        dVar.a = mutableList;
        dVar.notifyItemChanged(i);
    }

    public final void a(com.oplus.deviceplugin.sdk.ui.view.separatecardview.d dVar, MotionEvent motionEvent) {
        Object parent = dVar.getParent();
        if ((parent instanceof View ? (View) parent : null) == null) {
            return;
        }
        float x = ((motionEvent.getX() - r0.getLeft()) + this.f.getScrollX()) - dVar.getLeft();
        float y = ((motionEvent.getY() - r0.getTop()) + this.f.getScrollY()) - dVar.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setLocation(x, y);
        dVar.a(motionEventObtain);
        motionEventObtain.recycle();
    }

    public final com.oplus.deviceplugin.sdk.ui.view.separatecardview.d a(MotionEvent motionEvent) {
        LinearLayout linearLayout;
        View viewFindChildViewUnder = this.f.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
        if (viewFindChildViewUnder != null) {
            RecyclerView.ViewHolder childViewHolder = this.f.getChildViewHolder(viewFindChildViewUnder);
            com.oplus.deviceplugin.sdk.ui.adapter.b bVar = childViewHolder instanceof com.oplus.deviceplugin.sdk.ui.adapter.b ? (com.oplus.deviceplugin.sdk.ui.adapter.b) childViewHolder : null;
            if (bVar != null && (linearLayout = bVar.a) != null) {
                float x = (motionEvent.getX() - viewFindChildViewUnder.getLeft()) + this.f.getScrollX();
                float y = (motionEvent.getY() - viewFindChildViewUnder.getTop()) + this.f.getScrollY();
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = linearLayout.getChildAt(i);
                    childAt.getClass();
                    if (x >= childAt.getLeft() && x <= childAt.getRight() && y >= childAt.getTop() && y <= childAt.getBottom() && (childAt instanceof com.oplus.deviceplugin.sdk.ui.view.separatecardview.d)) {
                        return (com.oplus.deviceplugin.sdk.ui.view.separatecardview.d) childAt;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(char[][] r17, char r18, java.util.List r19, com.android.systemui.plugins.qs.IHostAbility r20) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.ui.panel.m.a(char[][], char, java.util.List, com.android.systemui.plugins.qs.IHostAbility):void");
    }
}
