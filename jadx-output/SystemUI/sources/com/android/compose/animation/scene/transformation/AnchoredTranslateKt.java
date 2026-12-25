package com.android.compose.animation.scene.transformation;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnchoredTranslateKt {
    private static final String TAG = "AnchoredTranslate";

    public static final String missingAnchorMessage(String str, ElementKey elementKey, ContentKey contentKey) {
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("\n        Anchor ", elementKey.getDebugName(), " does not have a target state in content ", contentKey != null ? contentKey.getDebugName() : null, ".\n        This either means that it was not composed at all during the transition or that it was\n        composed too late, for instance during layout/subcomposition. To avoid flickers in\n        ");
        sbM.append(str);
        sbM.append(", you should make sure that the composition and layout of anchor is *not*\n        deferred, for instance by moving it out of lazy layouts.\n        \n        Note that this warning can also be falsely triggered when this codepath is called earlier\n        than expected by SceneTransitionLayout because of semantics (see b/444993273).\n    ");
        return StringsKt__IndentKt.trimIndent(sbM.toString());
    }
}
