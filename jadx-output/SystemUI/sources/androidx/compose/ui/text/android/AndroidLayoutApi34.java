package androidx.compose.ui.text.android;

import android.graphics.RectF;
import android.text.GraphemeClusterSegmentFinder;
import android.text.Layout;
import android.text.SegmentFinder;
import androidx.compose.ui.text.android.selection.Api34SegmentFinder;
import androidx.compose.ui.text.android.selection.WordSegmentFinder;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidLayoutApi34 {
    public static final AndroidLayoutApi34 INSTANCE = new AndroidLayoutApi34();

    public final int[] getRangeForRect$ui_text(TextLayout textLayout, RectF rectF, int i, Function2 function2) {
        SegmentFinder androidSegmentFinder$ui_text = i == 1 ? Api34SegmentFinder.INSTANCE.toAndroidSegmentFinder$ui_text(new WordSegmentFinder(textLayout.getText(), textLayout.getWordIterator())) : new GraphemeClusterSegmentFinder(textLayout.getText(), textLayout.getTextPaint());
        Layout layout = textLayout.getLayout();
        AndroidLayoutApi34$$ExternalSyntheticLambda0 androidLayoutApi34$$ExternalSyntheticLambda0 = new AndroidLayoutApi34$$ExternalSyntheticLambda0();
        androidLayoutApi34$$ExternalSyntheticLambda0.f$0 = function2;
        VarHandle.storeStoreFence();
        return layout.getRangeForRect(rectF, androidSegmentFinder$ui_text, androidLayoutApi34$$ExternalSyntheticLambda0);
    }
}
