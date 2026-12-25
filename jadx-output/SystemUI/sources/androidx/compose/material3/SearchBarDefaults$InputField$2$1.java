package androidx.compose.material3;

import android.view.KeyEvent;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SearchBarDefaults$InputField$2$1 implements Function1 {
    public /* synthetic */ CoroutineScope $coroutineScope;
    public /* synthetic */ FocusManager $focusManager;
    public /* synthetic */ boolean $isInTouchMode;
    public /* synthetic */ SearchBarState $searchBarState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.SearchBarDefaults$InputField$2$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SearchBarState $searchBarState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SearchBarState searchBarState, Continuation continuation) {
            super(2, continuation);
            this.$searchBarState = searchBarState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$searchBarState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SearchBarState searchBarState = this.$searchBarState;
                this.label = 1;
                if (searchBarState.animateToExpanded(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyEvent keyEventM3704unboximpl = ((androidx.compose.ui.input.key.KeyEvent) obj).m3704unboximpl();
        SearchBarState searchBarState = this.$searchBarState;
        if (!this.$isInTouchMode && !SearchBarKt.isExpanded(searchBarState) && Key.m3402equalsimpl0(KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl), Key.Companion.m3474getDirectionDownEK5gGoQ())) {
            BuildersKt.launch$default(this.$coroutineScope, null, null, new AnonymousClass1(searchBarState, null), 3);
            return Boolean.TRUE;
        }
        if (!SearchBarKt.isExpanded(searchBarState) || !Key.m3402equalsimpl0(KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl), Key.Companion.m3474getDirectionDownEK5gGoQ())) {
            return Boolean.FALSE;
        }
        ((FocusOwnerImpl) this.$focusManager).m2776moveFocusaToIllA(FocusDirection.Companion.m2759getDowndhqQ8s(), true);
        return Boolean.TRUE;
    }
}
