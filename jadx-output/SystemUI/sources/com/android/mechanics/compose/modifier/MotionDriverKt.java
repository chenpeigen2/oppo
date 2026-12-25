package com.android.mechanics.compose.modifier;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.mechanics.GestureContext;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MotionDriverKt {
    private static final String TRAVERSAL_NODE_KEY = "MotionDriverNode";

    public static final MotionDriver findMotionDriver(DelegatableNode delegatableNode) {
        TraversableNode traversableNodeFindNearestAncestor = TraversableNodeKt.findNearestAncestor(delegatableNode, TRAVERSAL_NODE_KEY);
        MotionDriver motionDriver = traversableNodeFindNearestAncestor instanceof MotionDriver ? (MotionDriver) traversableNodeFindNearestAncestor : null;
        if (motionDriver != null) {
            return motionDriver;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Did you forget to add the `motionDriver()` modifier to a parent Composable?");
        return null;
    }

    public static final Modifier motionDriver(Modifier modifier, GestureContext gestureContext, String str) {
        MotionDriverKt$$ExternalSyntheticLambda0 motionDriverKt$$ExternalSyntheticLambda0 = new MotionDriverKt$$ExternalSyntheticLambda0(1);
        motionDriverKt$$ExternalSyntheticLambda0.f$0 = gestureContext;
        VarHandle.storeStoreFence();
        return modifier.then(new MotionDriverElement(motionDriverKt$$ExternalSyntheticLambda0, str));
    }

    public static final Modifier motionDriver(Modifier modifier, ContentScope contentScope, String str) {
        MotionDriverKt$$ExternalSyntheticLambda0 motionDriverKt$$ExternalSyntheticLambda0 = new MotionDriverKt$$ExternalSyntheticLambda0(0);
        motionDriverKt$$ExternalSyntheticLambda0.f$0 = contentScope;
        VarHandle.storeStoreFence();
        return modifier.then(new MotionDriverElement(motionDriverKt$$ExternalSyntheticLambda0, str));
    }
}
