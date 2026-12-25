package com.android.personalcontext.ace.visualizer.templates.message;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MessageVisualizerTemplate$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MessageVisualizerTemplate f$0;
    public /* synthetic */ MessageChip f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                MessageVisualizerTemplate messageVisualizerTemplate = this.f$0;
                RemoteActionChip remoteActionChip = (RemoteActionChip) this.f$1;
                int i = this.f$2;
                ((Integer) obj2).getClass();
                messageVisualizerTemplate.MessageRemoteActionChip(remoteActionChip, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                MessageVisualizerTemplate messageVisualizerTemplate2 = this.f$0;
                SuggestionChip suggestionChip = (SuggestionChip) this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).getClass();
                messageVisualizerTemplate2.MessageSuggestionChip$frameworks__libs__systemui__ace__src__com__android__personalcontext__ace__visualizer__android_common__personalcontext_ace_visualizer(suggestionChip, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            default:
                MessageVisualizerTemplate messageVisualizerTemplate3 = this.f$0;
                ClientActionChip clientActionChip = (ClientActionChip) this.f$1;
                int i3 = this.f$2;
                ((Integer) obj2).getClass();
                messageVisualizerTemplate3.MessageClientActionChip(clientActionChip, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
