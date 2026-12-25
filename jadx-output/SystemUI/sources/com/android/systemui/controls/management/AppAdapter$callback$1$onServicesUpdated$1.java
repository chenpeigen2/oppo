package com.android.systemui.controls.management;

import android.content.ComponentName;
import com.android.systemui.controls.ControlsServiceInfo;
import java.lang.invoke.VarHandle;
import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppAdapter$callback$1$onServicesUpdated$1 implements Runnable {
    public /* synthetic */ List $serviceInfos;
    public /* synthetic */ Executor $uiExecutor;
    public /* synthetic */ AppAdapter this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.management.AppAdapter$callback$1$onServicesUpdated$1$2, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass2 implements Runnable {
        public /* synthetic */ AppAdapter $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            this.$tmp0.notifyDataSetChanged();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Collator collator = Collator.getInstance(this.this$0.resources.getConfiguration().getLocales().get(0));
        collator.getClass();
        AppAdapter$callback$1$onServicesUpdated$1$run$$inlined$compareBy$1 appAdapter$callback$1$onServicesUpdated$1$run$$inlined$compareBy$1 = new AppAdapter$callback$1$onServicesUpdated$1$run$$inlined$compareBy$1();
        appAdapter$callback$1$onServicesUpdated$1$run$$inlined$compareBy$1.$comparator = collator;
        VarHandle.storeStoreFence();
        AppAdapter appAdapter = this.this$0;
        List list = this.$serviceInfos;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ControlsServiceInfo controlsServiceInfo = (ControlsServiceInfo) obj;
            if (controlsServiceInfo.getPanelActivity() != null) {
                Set set = appAdapter.authorizedPanels;
                ComponentName panelActivity = controlsServiceInfo.getPanelActivity();
                if (!CollectionsKt___CollectionsKt.contains(set, panelActivity != null ? panelActivity.getPackageName() : null)) {
                }
            }
            arrayList.add(obj);
        }
        appAdapter.listOfServices = CollectionsKt___CollectionsKt.sortedWith(arrayList, appAdapter$callback$1$onServicesUpdated$1$run$$inlined$compareBy$1);
        Executor executor = this.$uiExecutor;
        AppAdapter appAdapter2 = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$tmp0 = appAdapter2;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass2);
    }
}
