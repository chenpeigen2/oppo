package com.android.systemui.controls.ui;

import android.content.ComponentName;
import android.graphics.drawable.Drawable;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsUiControllerImpl$createCallback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ Function1 $onResult;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
        Set<String> authorizedPanels = controlsUiControllerImpl.authorizedPanelsRepository.getAuthorizedPanels();
        List<ControlsServiceInfo> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (ControlsServiceInfo controlsServiceInfo : list2) {
            int i = controlsServiceInfo.getServiceInfo().applicationInfo.uid;
            CharSequence charSequenceLoadLabel = controlsServiceInfo.loadLabel();
            Drawable drawableLoadIcon = controlsServiceInfo.loadIcon();
            ComponentName componentName = controlsServiceInfo.componentName;
            arrayList.add(new SelectionItem(charSequenceLoadLabel, "", drawableLoadIcon, componentName, i, authorizedPanels.contains(componentName.getPackageName()) ? controlsServiceInfo.getPanelActivity() : null));
        }
        DelayableExecutor uiExecutor = controlsUiControllerImpl.getUiExecutor();
        Function1 function1 = this.$onResult;
        ControlsUiControllerImpl$createPanelView$1 controlsUiControllerImpl$createPanelView$1 = new ControlsUiControllerImpl$createPanelView$1(1);
        controlsUiControllerImpl$createPanelView$1.this$0 = controlsUiControllerImpl;
        controlsUiControllerImpl$createPanelView$1.$pendingIntent = arrayList;
        controlsUiControllerImpl$createPanelView$1.$container = function1;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) uiExecutor).execute(controlsUiControllerImpl$createPanelView$1);
    }
}
