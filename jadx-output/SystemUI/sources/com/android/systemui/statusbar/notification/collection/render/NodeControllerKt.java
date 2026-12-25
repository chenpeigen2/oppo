package com.android.systemui.statusbar.notification.collection.render;

import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NodeControllerKt {
    public static final String treeSpecToStr(NodeSpec nodeSpec) {
        StringBuilder sb = new StringBuilder();
        treeSpecToStrHelper(nodeSpec, sb, "");
        return sb.toString();
    }

    public static final void treeSpecToStrHelper(NodeSpec nodeSpec, StringBuilder sb, String str) {
        sb.append(str + "{" + nodeSpec.getController().getNodeLabel() + "}\n");
        if (nodeSpec.getChildren().isEmpty()) {
            return;
        }
        String strConcat = str.concat("  ");
        Iterator<NodeSpec> it = nodeSpec.getChildren().iterator();
        while (it.hasNext()) {
            treeSpecToStrHelper(it.next(), sb, strConcat);
        }
    }
}
