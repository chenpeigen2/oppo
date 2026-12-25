package androidx.activity.compose;

import androidx.activity.BackEventCompat;
import androidx.activity.compose.internal.BackHandlerCompat;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ComposePredictiveBackHandler extends BackHandlerCompat {
    private Channel activeChannel;
    private Job activeJob;
    private Function2 currentOnBack;
    public boolean isPredictiveBack;
    private final CoroutineScope scope;

    public ComposePredictiveBackHandler(CoroutineScope coroutineScope, PredictiveBackHandlerInfo predictiveBackHandlerInfo) {
        super(predictiveBackHandlerInfo);
        this.scope = coroutineScope;
        this.currentOnBack = new ComposePredictiveBackHandler$currentOnBack$1(2, null);
    }

    public final Function2 getCurrentOnBack() {
        return this.currentOnBack;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    @Override // androidx.activity.compose.internal.BackHandlerCompat
    public final void onBackCancelled() {
        Channel channel = this.activeChannel;
        if (channel != null) {
            channel.cancel(new CancellationException("onBack cancelled"));
        }
        Job job = this.activeJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.activeChannel = null;
        this.activeJob = null;
        this.isPredictiveBack = false;
    }

    @Override // androidx.activity.compose.internal.BackHandlerCompat
    public final void onBackCompleted() {
        if (this.activeChannel != null && !this.isPredictiveBack) {
            onBackCancelled();
        }
        if (this.activeChannel == null) {
            this.isPredictiveBack = false;
            this.activeChannel = ChannelKt.Channel$default(-2, 4, BufferOverflow.SUSPEND);
            this.activeJob = BuildersKt.launch$default(this.scope, null, null, new ComposePredictiveBackHandler$launchNewGesture$1(this, null), 3);
        }
        Channel channel = this.activeChannel;
        if (channel != null) {
            channel.close(null);
        }
        this.isPredictiveBack = false;
    }

    @Override // androidx.activity.compose.internal.BackHandlerCompat
    public void onBackProgressed(BackEventCompat backEventCompat) {
        Channel channel = this.activeChannel;
        if (channel != null) {
            channel.mo11133trySendJP2dKIU(backEventCompat);
        }
    }

    @Override // androidx.activity.compose.internal.BackHandlerCompat
    public void onBackStarted(BackEventCompat backEventCompat) {
        onBackCancelled();
        if (super.isBackEnabled()) {
            this.isPredictiveBack = true;
            this.activeChannel = ChannelKt.Channel$default(-2, 4, BufferOverflow.SUSPEND);
            this.activeJob = BuildersKt.launch$default(this.scope, null, null, new ComposePredictiveBackHandler$launchNewGesture$1(this, null), 3);
        }
    }

    @Override // androidx.activity.compose.internal.BackHandlerCompat
    public void setBackEnabled(boolean z) {
        Job job;
        if (!z && super.isBackEnabled() && (job = this.activeJob) != null && !job.isActive()) {
            onBackCancelled();
        }
        super.setBackEnabled(z);
    }

    public final void setCurrentOnBack(Function2 function2) {
        this.currentOnBack = function2;
    }
}
