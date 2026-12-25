package androidx.compose.foundation.text;

import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.LinkInteractionListener;
import com.android.systemui.notifications.intelligence.rules.ui.composable.RuleRenderingHelperKt$appendClickableRegion$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextLinkScope$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ TextLinkScope f$0;
    public /* synthetic */ AnnotatedString.Range f$1;
    public /* synthetic */ UriHandler f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LinkInteractionListener linkInteractionListener;
        AnnotatedString.Range range = this.f$1;
        UriHandler uriHandler = this.f$2;
        LinkAnnotation linkAnnotation = (LinkAnnotation) range.getItem();
        if (linkAnnotation instanceof LinkAnnotation.Url) {
            LinkInteractionListener linkInteractionListener2 = ((LinkAnnotation.Url) linkAnnotation).getLinkInteractionListener();
            if (linkInteractionListener2 != null) {
                ((RuleRenderingHelperKt$appendClickableRegion$1) linkInteractionListener2).onClick(linkAnnotation);
            } else {
                try {
                    uriHandler.openUri(((LinkAnnotation.Url) linkAnnotation).getUrl());
                } catch (IllegalArgumentException unused) {
                }
            }
        } else if ((linkAnnotation instanceof LinkAnnotation.Clickable) && (linkInteractionListener = ((LinkAnnotation.Clickable) linkAnnotation).getLinkInteractionListener()) != null) {
            ((RuleRenderingHelperKt$appendClickableRegion$1) linkInteractionListener).onClick(linkAnnotation);
        }
        return Unit.INSTANCE;
    }
}
