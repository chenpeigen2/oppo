package com.android.systemui.controls.management;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.ComponentName;
import android.content.pm.ApplicationInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.android.systemui.R;
import com.android.systemui.controls.ControlStatus;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.TooltipManager;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.ControlsControllerKt;
import com.android.systemui.utils.SafeIconLoader;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsFavoritingActivity$loadControls$1$1 implements Consumer {
    public /* synthetic */ ComponentName $componentName;
    public /* synthetic */ CharSequence $emptyZoneString;
    public /* synthetic */ ControlsFavoritingActivity this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.management.ControlsFavoritingActivity$loadControls$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ boolean $error;
        public /* synthetic */ SafeIconLoader $safeIconLoader;
        public /* synthetic */ int $structureIndex;
        public /* synthetic */ ControlsFavoritingActivity this$0;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v2, types: [androidx.viewpager2.widget.ViewPager2] */
        @Override // java.lang.Runnable
        public final void run() {
            ControlsFavoritingActivity controlsFavoritingActivity = this.this$0;
            ViewPager2 viewPager2 = controlsFavoritingActivity.structurePager;
            if (viewPager2 == null) {
                viewPager2 = null;
            }
            viewPager2.setAdapter(new StructureAdapter(controlsFavoritingActivity.listOfStructures, this.this$0.userTracker.getUserId(), this.$safeIconLoader));
            ViewPager2 viewPager22 = this.this$0.structurePager;
            if (viewPager22 == null) {
                viewPager22 = null;
            }
            viewPager22.setCurrentItem(this.$structureIndex);
            boolean z = this.$error;
            ControlsFavoritingActivity controlsFavoritingActivity2 = this.this$0;
            if (z) {
                TextView textView = controlsFavoritingActivity2.statusText;
                if (textView == null) {
                    textView = null;
                }
                Resources resources = controlsFavoritingActivity2.getResources();
                Object obj = this.this$0.appName;
                if (obj == null) {
                    obj = "";
                }
                textView.setText(resources.getString(R.string.controls_favorite_load_error, obj));
                TextView textView2 = this.this$0.subtitleView;
                (textView2 != null ? textView2 : null).setVisibility(8);
                return;
            }
            boolean zIsEmpty = controlsFavoritingActivity2.listOfStructures.isEmpty();
            ControlsFavoritingActivity controlsFavoritingActivity3 = this.this$0;
            TextView textView3 = controlsFavoritingActivity3.statusText;
            if (zIsEmpty) {
                if (textView3 == null) {
                    textView3 = null;
                }
                textView3.setText(controlsFavoritingActivity3.getResources().getString(R.string.controls_favorite_load_none));
                TextView textView4 = this.this$0.subtitleView;
                (textView4 != null ? textView4 : null).setVisibility(8);
                return;
            }
            if (textView3 == null) {
                textView3 = null;
            }
            textView3.setVisibility(8);
            ControlsFavoritingActivity controlsFavoritingActivity4 = this.this$0;
            ManagementPageIndicator managementPageIndicator = controlsFavoritingActivity4.pageIndicator;
            if (managementPageIndicator == null) {
                managementPageIndicator = null;
            }
            managementPageIndicator.setNumPages(controlsFavoritingActivity4.listOfStructures.size());
            ManagementPageIndicator managementPageIndicator2 = this.this$0.pageIndicator;
            if (managementPageIndicator2 == null) {
                managementPageIndicator2 = null;
            }
            managementPageIndicator2.setLocation(0.0f);
            ControlsFavoritingActivity controlsFavoritingActivity5 = this.this$0;
            ManagementPageIndicator managementPageIndicator3 = controlsFavoritingActivity5.pageIndicator;
            if (managementPageIndicator3 == null) {
                managementPageIndicator3 = null;
            }
            managementPageIndicator3.setVisibility(controlsFavoritingActivity5.listOfStructures.size() > 1 ? 0 : 4);
            ControlsAnimations controlsAnimations = ControlsAnimations.INSTANCE;
            ManagementPageIndicator managementPageIndicator4 = this.this$0.pageIndicator;
            if (managementPageIndicator4 == null) {
                managementPageIndicator4 = null;
            }
            Animator animatorEnterAnimation = controlsAnimations.enterAnimation(managementPageIndicator4);
            final ControlsFavoritingActivity controlsFavoritingActivity6 = this.this$0;
            animatorEnterAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.controls.management.ControlsFavoritingActivity$loadControls$1$1$2$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ManagementPageIndicator managementPageIndicator5 = controlsFavoritingActivity6.pageIndicator;
                    if (managementPageIndicator5 == null) {
                        managementPageIndicator5 = null;
                    }
                    if (managementPageIndicator5.getVisibility() != 0 || controlsFavoritingActivity6.mTooltipManager == null) {
                        return;
                    }
                    int[] iArr = new int[2];
                    ManagementPageIndicator managementPageIndicator6 = controlsFavoritingActivity6.pageIndicator;
                    if (managementPageIndicator6 == null) {
                        managementPageIndicator6 = null;
                    }
                    managementPageIndicator6.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    ManagementPageIndicator managementPageIndicator7 = controlsFavoritingActivity6.pageIndicator;
                    if (managementPageIndicator7 == null) {
                        managementPageIndicator7 = null;
                    }
                    int width = (managementPageIndicator7.getWidth() / 2) + i;
                    int i2 = iArr[1];
                    ManagementPageIndicator managementPageIndicator8 = controlsFavoritingActivity6.pageIndicator;
                    int height = (managementPageIndicator8 != null ? managementPageIndicator8 : null).getHeight() + i2;
                    TooltipManager tooltipManager = controlsFavoritingActivity6.mTooltipManager;
                    if (tooltipManager != null) {
                        tooltipManager.show(width, height);
                    }
                }
            });
            animatorEnterAnimation.start();
            ?? r6 = this.this$0.structurePager;
            controlsAnimations.enterAnimation(r6 != 0 ? r6 : null).start();
        }
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i;
        ServiceInfo serviceInfo;
        ApplicationInfo applicationInfo;
        ControlsControllerKt.AnonymousClass1 anonymousClass1 = (ControlsControllerKt.AnonymousClass1) ((ControlsController.LoadData) obj);
        List<ControlStatus> allControls = anonymousClass1.getAllControls();
        List<String> favoritesIds = anonymousClass1.getFavoritesIds();
        boolean errorOnLoad = anonymousClass1.getErrorOnLoad();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : allControls) {
            CharSequence structure = ((ControlStatus) obj2).getControl().getStructure();
            if (structure == null) {
                structure = "";
            }
            Object arrayList = linkedHashMap.get(structure);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(structure, arrayList);
            }
            ((List) arrayList).add(obj2);
        }
        ControlsFavoritingActivity controlsFavoritingActivity = this.this$0;
        CharSequence charSequence = this.$emptyZoneString;
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList2.add(new StructureContainer((CharSequence) entry.getKey(), new AllModel((List) entry.getValue(), favoritesIds, charSequence, controlsFavoritingActivity.controlsModelCallback)));
        }
        ControlsFavoritingActivity$onCreate$$inlined$compareBy$1 controlsFavoritingActivity$onCreate$$inlined$compareBy$1 = this.this$0.comparator;
        Object obj3 = null;
        if (controlsFavoritingActivity$onCreate$$inlined$compareBy$1 == null) {
            controlsFavoritingActivity$onCreate$$inlined$compareBy$1 = null;
        }
        controlsFavoritingActivity.listOfStructures = CollectionsKt___CollectionsKt.sortedWith(arrayList2, controlsFavoritingActivity$onCreate$$inlined$compareBy$1);
        List list = this.this$0.listOfStructures;
        ControlsFavoritingActivity controlsFavoritingActivity2 = this.this$0;
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            i = -1;
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (Intrinsics.areEqual(((StructureContainer) it.next()).getStructureName(), controlsFavoritingActivity2.structureExtra)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1) {
            i2 = 0;
        }
        if (this.this$0.getIntent().getBooleanExtra(ControlsFavoritingActivity.EXTRA_SINGLE_STRUCTURE, false)) {
            ControlsFavoritingActivity controlsFavoritingActivity3 = this.this$0;
            controlsFavoritingActivity3.listOfStructures = CollectionsKt__CollectionsJVMKt.listOf(controlsFavoritingActivity3.listOfStructures.get(i2));
        }
        List<ControlsServiceInfo> currentServices = this.this$0.controlsListingController.getCurrentServices();
        ComponentName componentName = this.$componentName;
        Iterator<T> it2 = currentServices.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (Intrinsics.areEqual(((ControlsServiceInfo) next).componentName, componentName)) {
                obj3 = next;
                break;
            }
        }
        ControlsServiceInfo controlsServiceInfo = (ControlsServiceInfo) obj3;
        if (controlsServiceInfo != null && (serviceInfo = controlsServiceInfo.getServiceInfo()) != null && (applicationInfo = serviceInfo.applicationInfo) != null) {
            i = applicationInfo.uid;
        }
        SafeIconLoader safeIconLoaderCreate = this.this$0.safeIconLoaderFactory.create(i, this.$componentName.getPackageName(), this.this$0.userTracker.getUserId());
        Executor executor = this.this$0.executor;
        ControlsFavoritingActivity controlsFavoritingActivity4 = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = controlsFavoritingActivity4;
        anonymousClass2.$safeIconLoader = safeIconLoaderCreate;
        anonymousClass2.$structureIndex = i2;
        anonymousClass2.$error = errorOnLoad;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass2);
    }
}
