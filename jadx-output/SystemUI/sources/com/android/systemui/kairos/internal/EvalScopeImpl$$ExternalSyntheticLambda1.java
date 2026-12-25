package com.android.systemui.kairos.internal;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.EventsLoop;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.SwitchKt;
import com.android.systemui.kairos.internal.StateImplKt;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyKt__LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class EvalScopeImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EvalScopeImpl f$0;

    public /* synthetic */ EvalScopeImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        char c;
        NameData fullNameTag4;
        Object obj;
        NameData fullNameTag5;
        NameData fullNameTag6;
        int i = this.$r8$classId;
        EvalScopeImpl evalScopeImpl = this.f$0;
        switch (i) {
            case 0:
                KProperty[] kPropertyArr = EvalScopeImpl.$$delegatedProperties;
                EventsLoop eventsLoop = new EventsLoop();
                KProperty[] kPropertyArr2 = EvalScopeImpl.$$delegatedProperties;
                Events eventsMapCheap = EventsKt.mapCheap(eventsLoop.getValue(null, kPropertyArr2[0]), new EvalScopeImpl$$ExternalSyntheticLambda4());
                EvalScopeImpl$$ExternalSyntheticLambda1 evalScopeImpl$$ExternalSyntheticLambda1 = new EvalScopeImpl$$ExternalSyntheticLambda1(1);
                evalScopeImpl$$ExternalSyntheticLambda1.f$0 = evalScopeImpl;
                VarHandle.storeStoreFence();
                NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag(evalScopeImpl$$ExternalSyntheticLambda1), "TransactionScope.now");
                String[] strArr = {"switchedIn"};
                boolean z = TaggingKt.TaggingEnabled;
                if (!z) {
                    fullNameTag = NameTaggingDisabled.INSTANCE;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
                }
                String[] strArr2 = {"always"};
                if (!z) {
                    fullNameTag2 = NameTaggingDisabled.INSTANCE;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag2 = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
                }
                StateSource stateSource = new StateSource(LazyKt__LazyKt.lazyOf(new EventsInit(new Init(fullNameTag2, new InitKt$constInit$1(EvalScopeImplKt.alwaysImpl)))), fullNameTag);
                String[] strArr3 = {"calm"};
                if (!z) {
                    fullNameTag3 = NameTaggingDisabled.INSTANCE;
                } else if (fullNameTag instanceof NameTaggingDisabled) {
                    fullNameTag3 = fullNameTag;
                } else {
                    if (!(fullNameTag instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr3, "-")), ((FullNameTag) fullNameTag).getOperatorName());
                }
                String[] strArr4 = {"newValues"};
                if (!z) {
                    fullNameTag4 = NameTaggingDisabled.INSTANCE;
                    c = 0;
                } else if (fullNameTag3 instanceof NameTaggingDisabled) {
                    c = 0;
                    fullNameTag4 = fullNameTag3;
                } else {
                    if (!(fullNameTag3 instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    c = 0;
                    fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag3, strArr4, "-")), ((FullNameTag) fullNameTag3).getOperatorName());
                }
                StateImplKt$distinctChanges$newValues$1 stateImplKt$distinctChanges$newValues$1 = new StateImplKt$distinctChanges$newValues$1(stateSource);
                EvalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1 evalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1 = new EvalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1();
                evalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1.$nameData$inlined = fullNameTag4;
                evalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1.$transform$inlined = stateImplKt$distinctChanges$newValues$1;
                evalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1.$switchOff$inlined = eventsMapCheap;
                VarHandle.storeStoreFence();
                String[] strArr5 = {"newValues", "cached"};
                if (!z) {
                    fullNameTag5 = NameTaggingDisabled.INSTANCE;
                } else if (fullNameTag3 instanceof NameTaggingDisabled) {
                    fullNameTag5 = fullNameTag3;
                } else {
                    if (!(fullNameTag3 instanceof FullNameTag)) {
                        obj = null;
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return obj;
                    }
                    fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag3, strArr5, "-")), ((FullNameTag) fullNameTag3).getOperatorName());
                }
                EventsImpl eventsImplFilterPresentImpl = FilterNodeKt.filterPresentImpl(fullNameTag3, new StateImplKt.AnonymousClass1(PullNodesKt.cached(evalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1, fullNameTag5)));
                String[] strArr6 = {"activateState"};
                if (!z) {
                    fullNameTag6 = NameTaggingDisabled.INSTANCE;
                } else if (fullNameTag instanceof NameTaggingDisabled) {
                    fullNameTag6 = fullNameTag;
                } else {
                    if (!(fullNameTag instanceof FullNameTag)) {
                        obj = null;
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return obj;
                    }
                    fullNameTag6 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr6, "-")), ((FullNameTag) fullNameTag).getOperatorName());
                }
                Output output = new Output(fullNameTag6, new StateImplKt$activatedStateSource$$inlined$OneShot$1(eventsImplFilterPresentImpl, stateSource));
                output.setResult(Unit.INSTANCE);
                evalScopeImpl.scheduleOutput(output);
                eventsLoop.setValue(null, kPropertyArr2[c], SwitchKt.switchEvents(new StateInit(new Init(nameData, new InitKt$constInit$1(new StateImpl(fullNameTag, eventsImplFilterPresentImpl, stateSource)))), nameData));
                return eventsLoop.getValue(null, kPropertyArr2[c]);
            default:
                KProperty[] kPropertyArr3 = EvalScopeImpl.$$delegatedProperties;
                return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(evalScopeImpl.getEpoch(), "now(epoch=", ")");
        }
    }
}
