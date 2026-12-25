package com.oplus.deviceplugin.sdk.ui.panel;

import com.android.systemui.plugins.qs.IHostAbility;
import com.android.systemui.plugins.qs.SpanSizeInPlugin;
import com.oplus.deviceplugin.sdk.entity.PanelInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class l extends SuspendLambda implements Function2 {
    public final /* synthetic */ m a;
    public final /* synthetic */ PanelInfo b;
    public final /* synthetic */ SpanSizeInPlugin c;
    public final /* synthetic */ IHostAbility d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, PanelInfo panelInfo, SpanSizeInPlugin spanSizeInPlugin, IHostAbility iHostAbility, Continuation continuation) {
        super(2, continuation);
        this.a = mVar;
        this.b = panelInfo;
        this.c = spanSizeInPlugin;
        this.d = iHostAbility;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.a, this.b, this.c, this.d, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            kotlin.ResultKt.throwOnFailure(r8)
            com.oplus.deviceplugin.sdk.utils.PluginLog r8 = com.oplus.deviceplugin.sdk.utils.PluginLog.INSTANCE
            com.oplus.deviceplugin.sdk.ui.panel.m r0 = r7.a
            int r0 = r0.o
            com.oplus.deviceplugin.sdk.entity.PanelInfo r1 = r7.b
            java.util.List r1 = r1.getPanelDevices()
            int r1 = r1.size()
            com.android.systemui.plugins.qs.SpanSizeInPlugin r2 = r7.c
            com.oplus.deviceplugin.sdk.ui.panel.m r3 = r7.a
            boolean r3 = r3.getMaterialStrokeEnable()
            java.lang.String r4 = "new panelDevices.size = "
            java.lang.String r5 = "  spanSize "
            java.lang.String r6 = "updateView: old mPanelDeviceSize = "
            java.lang.StringBuilder r0 = androidx.collection.FloatList$$ExternalSyntheticOutline0.m(r6, r0, r1, r4, r5)
            r0.append(r2)
            java.lang.String r1 = " materialStrokeEnable "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "FixedSeparateModelPanel"
            r8.i(r1, r0)
            boolean r0 = com.oplus.deviceplugin.sdk.utils.PlatformUtils.getIsEditMode()
            if (r0 == 0) goto L86
            com.oplus.deviceplugin.sdk.ui.panel.m r0 = r7.a
            int r0 = r0.o
            com.oplus.deviceplugin.sdk.entity.PanelInfo r2 = r7.b
            java.util.List r2 = r2.getPanelDevices()
            int r2 = r2.size()
            if (r0 == r2) goto L86
            com.oplus.deviceplugin.sdk.ui.panel.m r0 = r7.a
            int r0 = r0.o
            r2 = -1
            if (r0 == r2) goto L86
            com.oplus.deviceplugin.sdk.entity.PanelInfo r0 = r7.b
            java.util.List r0 = r0.getPanelDevices()
            int r0 = r0.size()
            com.oplus.deviceplugin.sdk.ui.panel.m r2 = r7.a
            com.android.systemui.plugins.qs.SpanSizeInPlugin r3 = r7.c
            r2.getClass()
            int r2 = r3.getColSpan()
            r4 = 2
            if (r2 != r4) goto L7a
            int r2 = r3.getRowSpan()
            r3 = 1
            if (r2 != r3) goto L7a
            goto L7b
        L7a:
            r3 = 3
        L7b:
            if (r0 <= r3) goto L86
            java.lang.String r7 = "updateView edit state not support device size change"
            r8.i(r1, r7)
        L83:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L86:
            com.oplus.deviceplugin.sdk.entity.PanelInfo r8 = r7.b
            com.oplus.deviceplugin.sdk.entity.PanelState r8 = r8.getPanelState()
            com.oplus.deviceplugin.sdk.ui.panel.m.C = r8
            com.oplus.deviceplugin.sdk.ui.panel.m r8 = r7.a
            com.oplus.deviceplugin.sdk.entity.PanelInfo r0 = r7.b
            java.util.List r0 = r0.getPanelDevices()
            com.android.systemui.plugins.qs.IHostAbility r1 = r7.d
            com.android.systemui.plugins.qs.SpanSizeInPlugin r7 = r7.c
            com.oplus.deviceplugin.sdk.ui.panel.m.a(r8, r0, r1, r7)
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.ui.panel.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
