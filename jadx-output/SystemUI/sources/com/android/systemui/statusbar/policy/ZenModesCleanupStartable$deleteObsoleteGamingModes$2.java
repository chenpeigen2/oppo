package com.android.systemui.statusbar.policy;

import android.app.AutomaticZenRule;
import android.content.ComponentName;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class ZenModesCleanupStartable$deleteObsoleteGamingModes$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ ZenModesCleanupStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZenModesCleanupStartable$deleteObsoleteGamingModes$2(ZenModesCleanupStartable zenModesCleanupStartable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = zenModesCleanupStartable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ZenModesCleanupStartable$deleteObsoleteGamingModes$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ZenModesCleanupStartable$deleteObsoleteGamingModes$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Set<Map.Entry<String, AutomaticZenRule>> setEntrySet = this.this$0.getNotificationManager().getAutomaticZenRules().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : setEntrySet) {
            Map.Entry entry = (Map.Entry) obj2;
            if (!Intrinsics.areEqual(((AutomaticZenRule) entry.getValue()).getPackageName(), "com.android.systemui")) {
                ComponentName configurationActivity = ((AutomaticZenRule) entry.getValue()).getConfigurationActivity();
                if (Intrinsics.areEqual(configurationActivity != null ? configurationActivity.getPackageName() : null, "com.android.systemui")) {
                }
            }
            Set of = SetsKt__SetsKt.setOf((Object[]) new String[]{"android-app://com.android.systemui/game-mode-dnd-controller", "android-app://com.android.settings/game-mode-dnd-controller"});
            Uri conditionId = ((AutomaticZenRule) entry.getValue()).getConditionId();
            if (CollectionsKt___CollectionsKt.contains(of, conditionId != null ? conditionId.toString() : null)) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            this.this$0.getNotificationManager().removeAutomaticZenRule((String) ((Map.Entry) obj3).getKey());
        }
        return Unit.INSTANCE;
    }
}
