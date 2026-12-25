package com.android.personalcontext.ace.visualizer.templates.message;

import android.app.ActivityOptions;
import android.content.Context;
import android.util.Log;
import com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo;
import com.android.personalcontext.ace.visualizer.templates.utils.RemoteActionUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MessageVisualizerTemplate$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                RemoteActionChip remoteActionChip = (RemoteActionChip) this.f$0;
                Context context = (Context) this.f$1;
                Log.d(MessageVisualizerTemplate.TAG, "[MessagesEmbedded] remote action clicked");
                RemoteActionUtils.INSTANCE.execute(remoteActionChip.getRemoteAction(), context, 0, null, ActivityOptions.makeBasic());
                break;
            case 1:
                IInsightSurfaceClientInfo iInsightSurfaceClientInfo = (IInsightSurfaceClientInfo) this.f$0;
                SuggestionChip suggestionChip = (SuggestionChip) this.f$1;
                Log.d(MessageVisualizerTemplate.TAG, "[MessagesEmbedded] display insight clicked");
                iInsightSurfaceClientInfo.onReceiveInsight(suggestionChip.getInsight());
                break;
            default:
                IInsightSurfaceClientInfo iInsightSurfaceClientInfo2 = (IInsightSurfaceClientInfo) this.f$0;
                ClientActionChip clientActionChip = (ClientActionChip) this.f$1;
                Log.d(MessageVisualizerTemplate.TAG, "[MessagesEmbedded] client action clicked");
                iInsightSurfaceClientInfo2.onReceiveInsight(clientActionChip.getInsight());
                break;
        }
        return Unit.INSTANCE;
    }
}
