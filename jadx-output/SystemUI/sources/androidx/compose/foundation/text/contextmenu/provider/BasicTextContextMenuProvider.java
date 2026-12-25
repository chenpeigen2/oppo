package androidx.compose.foundation.text.contextmenu.provider;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BasicTextContextMenuProvider implements TextContextMenuProvider {
    private final Function5 contextMenuBlock;
    private final MutatorMutex mutatorMutex = new MutatorMutex();
    private final MutableState session$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SessionImpl implements TextContextMenuSession {
        private final Channel channel = ChannelKt.Channel$default(0, 7, null);
        private final TextContextMenuDataProvider dataProvider;

        public SessionImpl(BasicTextContextMenuProvider basicTextContextMenuProvider, TextContextMenuDataProvider textContextMenuDataProvider) {
            this.dataProvider = textContextMenuDataProvider;
        }

        public final Object awaitClose(Continuation continuation) {
            Object objReceive = this.channel.receive(continuation);
            return objReceive == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objReceive : Unit.INSTANCE;
        }

        @Override // androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession
        public final void close() {
            this.channel.mo11133trySendJP2dKIU(Unit.INSTANCE);
        }

        public final TextContextMenuDataProvider getDataProvider() {
            return this.dataProvider;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider$showTextContextMenu$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ SessionImpl $localSession;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SessionImpl sessionImpl, Continuation continuation) {
            super(1, continuation);
            this.$localSession = sessionImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return BasicTextContextMenuProvider.this.new AnonymousClass2(this.$localSession, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, kotlin.Unit] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BasicTextContextMenuProvider.this.setSession(this.$localSession);
                    SessionImpl sessionImpl = this.$localSession;
                    this.label = 1;
                    if (sessionImpl.awaitClose(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                BasicTextContextMenuProvider.this.setSession(null);
                this = Unit.INSTANCE;
                return this;
            } catch (Throwable th) {
                BasicTextContextMenuProvider.this.setSession(null);
                throw th;
            }
        }
    }

    public BasicTextContextMenuProvider(Function5 function5) {
        this.contextMenuBlock = function5;
    }

    private final SessionImpl getSession() {
        return (SessionImpl) this.session$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSession(SessionImpl sessionImpl) {
        this.session$delegate.setValue(sessionImpl);
    }

    public final void ContextMenu(Function0 function0, Composer composer, int i) {
        int i2;
        Function0 function02;
        Composer composerStartRestartGroup = composer.startRestartGroup(723898654);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(723898654, i2, -1, "androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider.ContextMenu (BasicTextContextMenuProvider.kt:137)");
            }
            SessionImpl session = getSession();
            if (session == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    BasicTextContextMenuProvider$$ExternalSyntheticLambda0 basicTextContextMenuProvider$$ExternalSyntheticLambda0 = new BasicTextContextMenuProvider$$ExternalSyntheticLambda0(0);
                    basicTextContextMenuProvider$$ExternalSyntheticLambda0.f$0 = this;
                    basicTextContextMenuProvider$$ExternalSyntheticLambda0.f$1 = function0;
                    basicTextContextMenuProvider$$ExternalSyntheticLambda0.f$2 = i;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(basicTextContextMenuProvider$$ExternalSyntheticLambda0);
                    return;
                }
                return;
            }
            function02 = function0;
            this.contextMenuBlock.invoke(session, session.getDataProvider(), function02, composerStartRestartGroup, Integer.valueOf((i2 << 6) & 896));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function02 = function0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            BasicTextContextMenuProvider$$ExternalSyntheticLambda0 basicTextContextMenuProvider$$ExternalSyntheticLambda02 = new BasicTextContextMenuProvider$$ExternalSyntheticLambda0(1);
            basicTextContextMenuProvider$$ExternalSyntheticLambda02.f$0 = this;
            basicTextContextMenuProvider$$ExternalSyntheticLambda02.f$1 = function02;
            basicTextContextMenuProvider$$ExternalSyntheticLambda02.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup2.updateScope(basicTextContextMenuProvider$$ExternalSyntheticLambda02);
        }
    }

    public final void cancel() {
        SessionImpl session = getSession();
        if (session != null) {
            session.close();
        }
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider
    public Object showTextContextMenu(TextContextMenuDataProvider textContextMenuDataProvider, Continuation continuation) {
        Object objMutate = this.mutatorMutex.mutate(MutatePriority.Default, new AnonymousClass2(new SessionImpl(this, textContextMenuDataProvider), null), continuation);
        return objMutate == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMutate : Unit.INSTANCE;
    }
}
