package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.android.systemui.bouncer.ui.viewmodel.EntryToken;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PinInputRow {
    private final SnapshotStateList entries = SnapshotStateKt.mutableStateListOf();
    private final ShapeAnimations shapeAnimations;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.composable.PinInputRow$playClearAllAnimation$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = PinInputRow.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<Object> list;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<Object> list2 = PinInputRow.this.entries.toList();
                List<Object> list3 = list2;
                PinInputRow pinInputRow = PinInputRow.this;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                int i2 = 0;
                for (Object obj2 : list3) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                        throw null;
                    }
                    arrayList.add(BuildersKt.launch$default(coroutineScope, null, null, new PinInputRow$playClearAllAnimation$2$1$1(pinInputRow, i2, (PinInputEntry) obj2, null), 3));
                    i2 = i3;
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = list2;
                this.label = 1;
                if (AwaitKt.joinAll(arrayList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = list2;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list = (List) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(PinInputRow.this.entries.removeAll(list));
        }
    }

    public PinInputRow(ShapeAnimations shapeAnimations) {
        this.shapeAnimations = shapeAnimations;
    }

    public final void Content(Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1466130778);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1466130778, i2, -1, "com.android.systemui.bouncer.ui.composable.PinInputRow.Content (PinInputDisplay.kt:402)");
            }
            Modifier modifierM493heightInVpY3zN4$default = SizeKt.m493heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), this.shapeAnimations.m5510getShapeSizeD9Ej5fM(), 0.0f, 2, null);
            Alignment.Companion companion = Alignment.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM493heightInVpY3zN4$default);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            Alignment.Vertical centerVertically = companion.getCenterVertically();
            Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(SizeKt.m491height3ABfNKs(Modifier.Companion, this.shapeAnimations.m5510getShapeSizeD9Ej5fM()), null, true, 1, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default);
            Function0 constructor2 = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, measurePolicyRowMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
            Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
            composerStartRestartGroup.startReplaceGroup(505505781);
            for (PinInputEntry pinInputEntry : this.entries) {
                composerStartRestartGroup.startMovableGroup(1947166618, pinInputEntry.getDigit());
                pinInputEntry.Content(composerStartRestartGroup, 0);
                composerStartRestartGroup.endMovableGroup();
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PinInputRow$$ExternalSyntheticLambda0 pinInputRow$$ExternalSyntheticLambda0 = new PinInputRow$$ExternalSyntheticLambda0();
            pinInputRow$$ExternalSyntheticLambda0.f$0 = this;
            pinInputRow$$ExternalSyntheticLambda0.f$1 = modifier;
            pinInputRow$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(pinInputRow$$ExternalSyntheticLambda0);
        }
    }

    public final ShapeAnimations getShapeAnimations() {
        return this.shapeAnimations;
    }

    public final boolean hasUnusedEntries() {
        SnapshotStateList snapshotStateList = this.entries;
        if (snapshotStateList != null && snapshotStateList.isEmpty()) {
            return false;
        }
        Iterator<E> it = snapshotStateList.iterator();
        while (it.hasNext()) {
            if (((PinInputEntry) it.next()).isUnused()) {
                return true;
            }
        }
        return false;
    }

    public final Object playClearAllAnimation(Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
    }

    public final void prune() {
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.entries, (Function1) new PinInputRow$$ExternalSyntheticLambda1());
    }

    public final void setDigits(List<EntryToken.Digit> list) {
        this.entries.clear();
        SnapshotStateList snapshotStateList = this.entries;
        List<EntryToken.Digit> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new PinInputEntry((EntryToken.Digit) it.next(), this.shapeAnimations));
        }
        snapshotStateList.addAll(arrayList);
    }

    public final void updateDigits(List<EntryToken.Digit> list, CoroutineScope coroutineScope) {
        List<EntryToken.Digit> list2 = list;
        SnapshotStateList snapshotStateList = this.entries;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList, 10));
        Iterator<E> it = snapshotStateList.iterator();
        while (it.hasNext()) {
            arrayList.add(((PinInputEntry) it.next()).getDigit());
        }
        List list3 = CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.minus((Iterable) list2, (Iterable) CollectionsKt___CollectionsKt.toSet(arrayList)));
        SnapshotStateList snapshotStateList2 = this.entries;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : snapshotStateList2) {
            PinInputEntry pinInputEntry = (PinInputEntry) obj;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(pinInputEntry.getDigit(), (EntryToken.Digit) it2.next())) {
                        break;
                    }
                }
            }
            arrayList2.add(obj);
        }
        List list4 = CollectionsKt___CollectionsKt.toList(arrayList2);
        SnapshotStateList snapshotStateList3 = this.entries;
        List list5 = list3;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        Iterator it3 = list5.iterator();
        while (it3.hasNext()) {
            PinInputEntry pinInputEntry2 = new PinInputEntry((EntryToken.Digit) it3.next(), this.shapeAnimations);
            BuildersKt.launch$default(coroutineScope, null, null, new PinInputRow$updateDigits$1$1$1(pinInputEntry2, null), 3);
            arrayList3.add(pinInputEntry2);
        }
        snapshotStateList3.addAll(arrayList3);
        Iterator it4 = list4.iterator();
        while (it4.hasNext()) {
            BuildersKt.launch$default(coroutineScope, null, null, new PinInputRow$updateDigits$2$1((PinInputEntry) it4.next(), null), 3);
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(this.entries, new PinInputRow$updateDigits$$inlined$compareBy$1());
    }
}
