package androidx.compose.runtime.internal;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.ScopeUpdateScope;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ComposableLambdaImpl implements ComposableLambda {
    private Object _block;
    public final int key;
    private RecomposeScope scope;
    private List<RecomposeScope> scopes;
    public final boolean tracked;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.runtime.internal.ComposableLambdaImpl$invoke$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function2 {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            int iIntValue = ((Number) obj2).intValue();
            ((ComposableLambdaImpl) this.receiver).invoke((Composer) obj, iIntValue);
            return Unit.INSTANCE;
        }
    }

    public ComposableLambdaImpl(int i, boolean z, Object obj) {
        this.key = i;
        this.tracked = z;
        this._block = obj;
    }

    public final int getKey() {
        return this.key;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Composer composer, int i, int i2) {
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        int iBitsForSlot = i2 | (composerStartRestartGroup.changed(this) ? ComposableLambdaKt.bitsForSlot(2, 18) : ComposableLambdaKt.bitsForSlot(1, 18));
        Object obj19 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(21, obj19);
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) ((ComposableLambda) obj19);
        composableLambdaImpl.getClass();
        Object objInvoke = composableLambdaImpl.invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, composerStartRestartGroup, i, iBitsForSlot);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda6 composableLambdaImpl$$ExternalSyntheticLambda6 = new ComposableLambdaImpl$$ExternalSyntheticLambda6();
            composableLambdaImpl$$ExternalSyntheticLambda6.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$6 = obj6;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$7 = obj7;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$8 = obj8;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$9 = obj9;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$10 = obj10;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$11 = obj11;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$12 = obj12;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$13 = obj13;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$14 = obj14;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$15 = obj15;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$16 = obj16;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$17 = obj17;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$18 = obj18;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$19 = i;
            composableLambdaImpl$$ExternalSyntheticLambda6.f$20 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda6);
        }
        return objInvoke;
    }

    public final void trackRead(Composer composer) {
        RecomposeScope recomposeScope;
        if (!this.tracked || (recomposeScope = composer.getRecomposeScope()) == null) {
            return;
        }
        composer.recordUsed(recomposeScope);
        if (ComposableLambdaKt.replacableWith(this.scope, recomposeScope)) {
            this.scope = recomposeScope;
            return;
        }
        List<RecomposeScope> list = this.scopes;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.scopes = arrayList;
            arrayList.add(recomposeScope);
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (ComposableLambdaKt.replacableWith(list.get(i), recomposeScope)) {
                list.set(i, recomposeScope);
                return;
            }
        }
        list.add(recomposeScope);
    }

    public final void update(Object obj) {
        if (Intrinsics.areEqual(this._block, obj)) {
            return;
        }
        boolean z = this._block == null;
        this._block = obj;
        if (z || !this.tracked) {
            return;
        }
        RecomposeScope recomposeScope = this.scope;
        if (recomposeScope != null) {
            ((RecomposeScopeImpl) recomposeScope).invalidate();
            this.scope = null;
        }
        List<RecomposeScope> list = this.scopes;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((RecomposeScopeImpl) list.get(i)).invalidate();
            }
            list.clear();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke(obj, (Composer) obj2, ((Number) obj3).intValue());
    }

    @Override // kotlin.jvm.functions.Function4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return invoke(obj, obj2, (Composer) obj3, ((Number) obj4).intValue());
    }

    @Override // kotlin.jvm.functions.Function5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return invoke(obj, obj2, obj3, (Composer) obj4, ((Number) obj5).intValue());
    }

    @Override // kotlin.jvm.functions.Function6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return invoke(obj, obj2, obj3, obj4, (Composer) obj5, ((Number) obj6).intValue());
    }

    @Override // kotlin.jvm.functions.Function7
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return invoke(obj, obj2, obj3, obj4, obj5, (Composer) obj6, ((Number) obj7).intValue());
    }

    @Override // kotlin.jvm.functions.Function8
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return invoke(obj, obj2, obj3, obj4, obj5, obj6, (Composer) obj7, ((Number) obj8).intValue());
    }

    public Object invoke(Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 0);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 0);
        }
        int i2 = i | iBitsForSlot;
        Object obj = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, obj);
        Object objInvoke = ((Function2) obj).invoke(composerStartRestartGroup, Integer.valueOf(i2));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new AnonymousClass1(2, this, ComposableLambdaImpl.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8));
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 1);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 1);
        }
        Object obj2 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, obj2);
        Object objInvoke = ((Function3) obj2).invoke(obj, composerStartRestartGroup, Integer.valueOf(iBitsForSlot | i));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda8 composableLambdaImpl$$ExternalSyntheticLambda8 = new ComposableLambdaImpl$$ExternalSyntheticLambda8();
            composableLambdaImpl$$ExternalSyntheticLambda8.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda8.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda8.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda8);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 2);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 2);
        }
        Object obj3 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(4, obj3);
        Object objInvoke = ((Function4) obj3).invoke(obj, obj2, composerStartRestartGroup, Integer.valueOf(iBitsForSlot | i));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda4 composableLambdaImpl$$ExternalSyntheticLambda4 = new ComposableLambdaImpl$$ExternalSyntheticLambda4();
            composableLambdaImpl$$ExternalSyntheticLambda4.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda4.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda4.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda4.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda4);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 3);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 3);
        }
        Object obj4 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(5, obj4);
        Object objInvoke = ((Function5) obj4).invoke(obj, obj2, obj3, composerStartRestartGroup, Integer.valueOf(iBitsForSlot | i));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda5 composableLambdaImpl$$ExternalSyntheticLambda5 = new ComposableLambdaImpl$$ExternalSyntheticLambda5();
            composableLambdaImpl$$ExternalSyntheticLambda5.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda5.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda5.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda5.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda5.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda5);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 4);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 4);
        }
        Object obj5 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(6, obj5);
        Object objInvoke = ((Function6) obj5).invoke(obj, obj2, obj3, obj4, composerStartRestartGroup, Integer.valueOf(iBitsForSlot | i));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda14 composableLambdaImpl$$ExternalSyntheticLambda14 = new ComposableLambdaImpl$$ExternalSyntheticLambda14();
            composableLambdaImpl$$ExternalSyntheticLambda14.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda14.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda14.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda14.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda14.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda14.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda14);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 5);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 5);
        }
        Object obj6 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(7, obj6);
        Object objInvoke = ((Function7) obj6).invoke(obj, obj2, obj3, obj4, obj5, composerStartRestartGroup, Integer.valueOf(iBitsForSlot | i));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda9 composableLambdaImpl$$ExternalSyntheticLambda9 = new ComposableLambdaImpl$$ExternalSyntheticLambda9();
            composableLambdaImpl$$ExternalSyntheticLambda9.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda9.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda9.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda9.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda9.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda9.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda9.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda9);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 6);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 6);
        }
        Object obj7 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(8, obj7);
        Object objInvoke = ((Function8) obj7).invoke(obj, obj2, obj3, obj4, obj5, obj6, composerStartRestartGroup, Integer.valueOf(iBitsForSlot | i));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda17 composableLambdaImpl$$ExternalSyntheticLambda17 = new ComposableLambdaImpl$$ExternalSyntheticLambda17();
            composableLambdaImpl$$ExternalSyntheticLambda17.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda17.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda17.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda17.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda17.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda17.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda17.f$6 = obj6;
            composableLambdaImpl$$ExternalSyntheticLambda17.f$7 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda17);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 7);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 7);
        }
        Object obj8 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(9, obj8);
        Integer numValueOf = Integer.valueOf(iBitsForSlot | i);
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) ((Function9) obj8);
        composableLambdaImpl.getClass();
        Object objInvoke = composableLambdaImpl.invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, composerStartRestartGroup, numValueOf.intValue());
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda15 composableLambdaImpl$$ExternalSyntheticLambda15 = new ComposableLambdaImpl$$ExternalSyntheticLambda15();
            composableLambdaImpl$$ExternalSyntheticLambda15.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda15.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda15.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda15.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda15.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda15.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda15.f$6 = obj6;
            composableLambdaImpl$$ExternalSyntheticLambda15.f$7 = obj7;
            composableLambdaImpl$$ExternalSyntheticLambda15.f$8 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda15);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 8);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 8);
        }
        Object obj9 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(10, obj9);
        Integer numValueOf = Integer.valueOf(iBitsForSlot | i);
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) ((Function10) obj9);
        composableLambdaImpl.getClass();
        Object objInvoke = composableLambdaImpl.invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, composerStartRestartGroup, numValueOf.intValue());
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda2 composableLambdaImpl$$ExternalSyntheticLambda2 = new ComposableLambdaImpl$$ExternalSyntheticLambda2();
            composableLambdaImpl$$ExternalSyntheticLambda2.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda2.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda2.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda2.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda2.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda2.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda2.f$6 = obj6;
            composableLambdaImpl$$ExternalSyntheticLambda2.f$7 = obj7;
            composableLambdaImpl$$ExternalSyntheticLambda2.f$8 = obj8;
            composableLambdaImpl$$ExternalSyntheticLambda2.f$9 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda2);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 9);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 9);
        }
        Object obj10 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(11, obj10);
        Integer numValueOf = Integer.valueOf(iBitsForSlot | i);
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) ((Function11) obj10);
        composableLambdaImpl.getClass();
        Object objInvoke = composableLambdaImpl.invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, composerStartRestartGroup, numValueOf.intValue());
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda11 composableLambdaImpl$$ExternalSyntheticLambda11 = new ComposableLambdaImpl$$ExternalSyntheticLambda11();
            composableLambdaImpl$$ExternalSyntheticLambda11.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda11.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda11.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda11.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda11.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda11.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda11.f$6 = obj6;
            composableLambdaImpl$$ExternalSyntheticLambda11.f$7 = obj7;
            composableLambdaImpl$$ExternalSyntheticLambda11.f$8 = obj8;
            composableLambdaImpl$$ExternalSyntheticLambda11.f$9 = obj9;
            composableLambdaImpl$$ExternalSyntheticLambda11.f$10 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda11);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Composer composer, int i, int i2) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 10);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 10);
        }
        int i3 = i2 | iBitsForSlot;
        Object obj11 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(13, obj11);
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) ((ComposableLambda) obj11);
        composableLambdaImpl.getClass();
        Object objInvoke = composableLambdaImpl.invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, composerStartRestartGroup, i, i3);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda12 composableLambdaImpl$$ExternalSyntheticLambda12 = new ComposableLambdaImpl$$ExternalSyntheticLambda12();
            composableLambdaImpl$$ExternalSyntheticLambda12.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda12.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda12.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda12.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda12.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda12.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda12.f$6 = obj6;
            composableLambdaImpl$$ExternalSyntheticLambda12.f$7 = obj7;
            composableLambdaImpl$$ExternalSyntheticLambda12.f$8 = obj8;
            composableLambdaImpl$$ExternalSyntheticLambda12.f$9 = obj9;
            composableLambdaImpl$$ExternalSyntheticLambda12.f$10 = obj10;
            composableLambdaImpl$$ExternalSyntheticLambda12.f$11 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda12);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Composer composer, int i, int i2) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 11);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 11);
        }
        int i3 = i2 | iBitsForSlot;
        Object obj12 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(14, obj12);
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) ((ComposableLambda) obj12);
        composableLambdaImpl.getClass();
        Object objInvoke = composableLambdaImpl.invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, composerStartRestartGroup, i, i3);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda7 composableLambdaImpl$$ExternalSyntheticLambda7 = new ComposableLambdaImpl$$ExternalSyntheticLambda7();
            composableLambdaImpl$$ExternalSyntheticLambda7.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda7.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda7.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda7.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda7.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda7.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda7.f$6 = obj6;
            composableLambdaImpl$$ExternalSyntheticLambda7.f$7 = obj7;
            composableLambdaImpl$$ExternalSyntheticLambda7.f$8 = obj8;
            composableLambdaImpl$$ExternalSyntheticLambda7.f$9 = obj9;
            composableLambdaImpl$$ExternalSyntheticLambda7.f$10 = obj10;
            composableLambdaImpl$$ExternalSyntheticLambda7.f$11 = obj11;
            composableLambdaImpl$$ExternalSyntheticLambda7.f$12 = i;
            composableLambdaImpl$$ExternalSyntheticLambda7.f$13 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda7);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Composer composer, int i, int i2) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 12);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 12);
        }
        int i3 = i2 | iBitsForSlot;
        Object obj13 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(15, obj13);
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) ((ComposableLambda) obj13);
        composableLambdaImpl.getClass();
        Object objInvoke = composableLambdaImpl.invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, composerStartRestartGroup, i, i3);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda1 composableLambdaImpl$$ExternalSyntheticLambda1 = new ComposableLambdaImpl$$ExternalSyntheticLambda1();
            composableLambdaImpl$$ExternalSyntheticLambda1.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$6 = obj6;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$7 = obj7;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$8 = obj8;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$9 = obj9;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$10 = obj10;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$11 = obj11;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$12 = obj12;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$13 = i;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$14 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda1);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Composer composer, int i, int i2) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 13);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 13);
        }
        int i3 = i2 | iBitsForSlot;
        Object obj14 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(16, obj14);
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) ((ComposableLambda) obj14);
        composableLambdaImpl.getClass();
        Object objInvoke = composableLambdaImpl.invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, composerStartRestartGroup, i, i3);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda0 composableLambdaImpl$$ExternalSyntheticLambda0 = new ComposableLambdaImpl$$ExternalSyntheticLambda0();
            composableLambdaImpl$$ExternalSyntheticLambda0.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$6 = obj6;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$7 = obj7;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$8 = obj8;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$9 = obj9;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$10 = obj10;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$11 = obj11;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$12 = obj12;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$13 = obj13;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$14 = i;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$15 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda0);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Composer composer, int i, int i2) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 14);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 14);
        }
        int i3 = i2 | iBitsForSlot;
        Object obj15 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(17, obj15);
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) ((ComposableLambda) obj15);
        composableLambdaImpl.getClass();
        Object objInvoke = composableLambdaImpl.invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, composerStartRestartGroup, i, i3);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda10 composableLambdaImpl$$ExternalSyntheticLambda10 = new ComposableLambdaImpl$$ExternalSyntheticLambda10();
            composableLambdaImpl$$ExternalSyntheticLambda10.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$6 = obj6;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$7 = obj7;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$8 = obj8;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$9 = obj9;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$10 = obj10;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$11 = obj11;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$12 = obj12;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$13 = obj13;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$14 = obj14;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$15 = i;
            composableLambdaImpl$$ExternalSyntheticLambda10.f$16 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda10);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Composer composer, int i, int i2) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 15);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 15);
        }
        int i3 = i2 | iBitsForSlot;
        Object obj16 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(18, obj16);
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) ((ComposableLambda) obj16);
        composableLambdaImpl.getClass();
        Object objInvoke = composableLambdaImpl.invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, composerStartRestartGroup, i, i3);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda3 composableLambdaImpl$$ExternalSyntheticLambda3 = new ComposableLambdaImpl$$ExternalSyntheticLambda3();
            composableLambdaImpl$$ExternalSyntheticLambda3.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$6 = obj6;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$7 = obj7;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$8 = obj8;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$9 = obj9;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$10 = obj10;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$11 = obj11;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$12 = obj12;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$13 = obj13;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$14 = obj14;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$15 = obj15;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$16 = i;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$17 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda3);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Composer composer, int i, int i2) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 16);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 16);
        }
        int i3 = i2 | iBitsForSlot;
        Object obj17 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(19, obj17);
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) ((ComposableLambda) obj17);
        composableLambdaImpl.getClass();
        Object objInvoke = composableLambdaImpl.invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, composerStartRestartGroup, i, i3);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda13 composableLambdaImpl$$ExternalSyntheticLambda13 = new ComposableLambdaImpl$$ExternalSyntheticLambda13();
            composableLambdaImpl$$ExternalSyntheticLambda13.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$6 = obj6;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$7 = obj7;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$8 = obj8;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$9 = obj9;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$10 = obj10;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$11 = obj11;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$12 = obj12;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$13 = obj13;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$14 = obj14;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$15 = obj15;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$16 = obj16;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$17 = i;
            composableLambdaImpl$$ExternalSyntheticLambda13.f$18 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda13);
        }
        return objInvoke;
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Composer composer, int i, int i2) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 17);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 17);
        }
        int i3 = i2 | iBitsForSlot;
        Object obj18 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(20, obj18);
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) ((ComposableLambda) obj18);
        composableLambdaImpl.getClass();
        Object objInvoke = composableLambdaImpl.invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, composerStartRestartGroup, i, i3);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda16 composableLambdaImpl$$ExternalSyntheticLambda16 = new ComposableLambdaImpl$$ExternalSyntheticLambda16();
            composableLambdaImpl$$ExternalSyntheticLambda16.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$6 = obj6;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$7 = obj7;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$8 = obj8;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$9 = obj9;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$10 = obj10;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$11 = obj11;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$12 = obj12;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$13 = obj13;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$14 = obj14;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$15 = obj15;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$16 = obj16;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$17 = obj17;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$18 = i;
            composableLambdaImpl$$ExternalSyntheticLambda16.f$19 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda16);
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((Composer) obj, ((Number) obj2).intValue());
    }
}
