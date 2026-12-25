package com.android.personalcontext.ace.visualizer.templates.message;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.personalcontext.ace.visualizer.templates.utils.TintableIcon;
import com.android.personalcontext.ace.visualizer.templates.utils.TintableIconKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MessageVisualizerTemplate$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MessageVisualizerTemplate f$0;
    public /* synthetic */ MessageChip f$1;
    public /* synthetic */ Context f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        TintableIcon tintableIconAsTintableIcon = null;
        switch (this.$r8$classId) {
            case 0:
                MessageVisualizerTemplate messageVisualizerTemplate = this.f$0;
                RemoteActionChip remoteActionChip = (RemoteActionChip) this.f$1;
                Context context = this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1635972507, iIntValue, -1, "com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MessageRemoteActionChip.<anonymous> (MessageVisualizerTemplate.kt:151)");
                    }
                    String title = remoteActionChip.getTitle();
                    String contentDescription = remoteActionChip.getContentDescription();
                    Icon icon = remoteActionChip.getIcon();
                    messageVisualizerTemplate.MessageRowContent(title, null, contentDescription, (icon == null || (bitmap = MessageVisualizerTemplate.toBitmap(icon, context)) == null) ? null : TintableIconKt.asTintableIcon(bitmap, false), composer, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                MessageVisualizerTemplate messageVisualizerTemplate2 = this.f$0;
                SuggestionChip suggestionChip = (SuggestionChip) this.f$1;
                Context context2 = this.f$2;
                boolean z = false;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if ((iIntValue2 & 3) != 2) {
                    z = true;
                }
                if (composer2.shouldExecute(z, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1781824795, iIntValue2, -1, "com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MessageSuggestionChip.<anonymous> (MessageVisualizerTemplate.kt:191)");
                    }
                    String title2 = suggestionChip.getTitle();
                    String subtitle = suggestionChip.getSubtitle();
                    String contentDescription2 = suggestionChip.getContentDescription();
                    Icon icon2 = suggestionChip.getIcon();
                    messageVisualizerTemplate2.MessageRowContent(title2, subtitle, contentDescription2, (icon2 == null || (bitmap2 = MessageVisualizerTemplate.toBitmap(icon2, context2)) == null) ? null : TintableIconKt.asTintableIcon(bitmap2, true), composer2, 0, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            default:
                MessageVisualizerTemplate messageVisualizerTemplate3 = this.f$0;
                ClientActionChip clientActionChip = (ClientActionChip) this.f$1;
                Context context3 = this.f$2;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (composer3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-149723077, iIntValue3, -1, "com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MessageClientActionChip.<anonymous> (MessageVisualizerTemplate.kt:171)");
                    }
                    String title3 = clientActionChip.getTitle();
                    String contentDescription3 = clientActionChip.getContentDescription();
                    Icon icon3 = clientActionChip.getIcon();
                    if (icon3 != null && (bitmap3 = MessageVisualizerTemplate.toBitmap(icon3, context3)) != null) {
                        tintableIconAsTintableIcon = TintableIconKt.asTintableIcon(bitmap3, false);
                    }
                    messageVisualizerTemplate3.MessageRowContent(title3, null, contentDescription3, tintableIconAsTintableIcon, composer3, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
