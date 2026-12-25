package com.android.systemui.statusbar.notification.collection.render;

import android.os.Trace;
import android.view.View;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.DependencyEx;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ShadeViewDiffer {
    private final ShadeViewDifferLogger logger;
    private final Map<NodeController, ShadeNode> nodes;
    private final ShadeNode rootNode;
    private final Lazy shadeViewDifferEx$delegate;

    public ShadeViewDiffer(NodeController nodeController, ShadeViewDifferLogger shadeViewDifferLogger) {
        this.logger = shadeViewDifferLogger;
        ShadeNode shadeNode = new ShadeNode(nodeController);
        this.rootNode = shadeNode;
        this.nodes = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(nodeController, shadeNode));
        this.shadeViewDifferEx$delegate = LazyKt__LazyJVMKt.lazy(new ShadeViewDiffer$$ExternalSyntheticLambda0());
    }

    public static final void detachChildren$lambda$5$detachRecursively(Map map, ShadeViewDiffer shadeViewDiffer, ShadeNode shadeNode, Map map2) {
        NodeSpec parent;
        NodeSpec nodeSpec = (NodeSpec) map2.get(shadeNode.getController());
        for (int childCount = shadeNode.getChildCount() - 1; -1 < childCount; childCount--) {
            ShadeNode shadeNode2 = (ShadeNode) map.get(shadeNode.getChildAt(childCount));
            if (shadeNode2 != null) {
                NodeSpec nodeSpec2 = (NodeSpec) map2.get(shadeNode2.getController());
                ShadeNode node = (nodeSpec2 == null || (parent = nodeSpec2.getParent()) == null) ? null : shadeViewDiffer.getNode(parent);
                if (!Intrinsics.areEqual(node, shadeNode)) {
                    boolean z = node == null;
                    if (z) {
                        shadeViewDiffer.nodes.remove(shadeNode2.getController());
                    }
                    if (z && nodeSpec == null && shadeNode2.offerToKeepInParentForAnimation()) {
                        shadeViewDiffer.logger.logSkipDetachingChild(shadeNode2.getLabel(), shadeNode.getLabel(), !z, true);
                    } else {
                        boolean z2 = !z;
                        shadeViewDiffer.logger.logDetachingChild(shadeNode2.getLabel(), z2, nodeSpec == null, shadeNode.getLabel(), node != null ? node.getLabel() : null);
                        shadeNode.removeChild(shadeNode2, z2);
                        shadeNode2.setParent(null);
                    }
                }
                if (shadeNode2.getController().getChildCount() > 0) {
                    detachChildren$lambda$5$detachRecursively(map, shadeViewDiffer, shadeNode2, map2);
                }
            }
        }
    }

    private final ShadeViewDifferEx getShadeViewDifferEx() {
        return (ShadeViewDifferEx) this.shadeViewDifferEx$delegate.getValue();
    }

    public static void registerNodes(NodeSpec nodeSpec, Map map) {
        if (map.containsKey(nodeSpec.getController())) {
            throw new DuplicateNodeException(Bundler$$ExternalSyntheticOutline0.m("Node ", nodeSpec.getController().getNodeLabel(), " appears more than once"));
        }
        map.put(nodeSpec.getController(), nodeSpec);
        if (nodeSpec.getChildren().isEmpty()) {
            return;
        }
        Iterator<NodeSpec> it = nodeSpec.getChildren().iterator();
        while (it.hasNext()) {
            registerNodes(it.next(), map);
        }
    }

    public final void applySpec(NodeSpec nodeSpec) {
        String str = Trace.isTagEnabled(4096L) ? "ShadeViewDiffer.applySpec" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                registerNodes(nodeSpec, linkedHashMap);
                if (Intrinsics.areEqual(nodeSpec.getController(), this.rootNode.getController())) {
                    detachChildren(this.rootNode, linkedHashMap);
                    attachChildren(this.rootNode, linkedHashMap);
                } else {
                    throw new IllegalArgumentException("Tree root " + nodeSpec.getController().getNodeLabel() + " does not match own root at " + this.rootNode.getLabel());
                }
            } catch (DuplicateNodeException e) {
                this.logger.logDuplicateNodeInTree(nodeSpec, e);
                throw e;
            }
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final void attachChildren(ShadeNode shadeNode, Map map) {
        String str = Trace.isTagEnabled(4096L) ? "attachChildren" : null;
        int i = 0;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            Object obj = map.get(shadeNode.getController());
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            for (NodeSpec nodeSpec : ((NodeSpec) obj).getChildren()) {
                int i2 = i + 1;
                View childAt = shadeNode.getChildAt(i);
                ShadeNode node = getNode(nodeSpec);
                if (!Intrinsics.areEqual(node.getView(), childAt)) {
                    if (node.removeFromParentIfKeptForAnimation()) {
                        this.logger.logDetachingChild(node.getLabel(), false, true, null, null);
                    }
                    ShadeNode parent = node.getParent();
                    if (parent == null) {
                        this.logger.logAttachingChild(node.getLabel(), shadeNode.getLabel(), i);
                        shadeNode.addChildAt(node, i);
                        node.setParent(shadeNode);
                    } else {
                        if (parent != shadeNode) {
                            String label = node.getLabel();
                            String label2 = shadeNode.getLabel();
                            ShadeNode parent2 = node.getParent();
                            throw new IllegalStateException("Child " + label + " should have parent " + label2 + " but is actually " + (parent2 != null ? parent2.getLabel() : null));
                        }
                        this.logger.logMovingChild(node.getLabel(), shadeNode.getLabel(), i);
                        if (getShadeViewDifferEx().isReorderingAllowed() || getShadeViewDifferEx().isSupportToFirst(node.getView())) {
                            shadeNode.moveChildTo(node, i);
                        } else {
                            getShadeViewDifferEx().notifyAppUpdateListener();
                        }
                    }
                }
                ShadeViewDifferEx shadeViewDifferEx = (ShadeViewDifferEx) DependencyEx.sDependency.getDependency(ShadeViewDifferEx.class);
                if (shadeViewDifferEx != null) {
                    shadeViewDifferEx.checkNodeVisibility(nodeSpec.getKeepGone(), node.getView());
                }
                node.resetKeepInParentForAnimation();
                if (!nodeSpec.getChildren().isEmpty()) {
                    attachChildren(node, map);
                }
                i = i2;
            }
            if (z) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final void detachChildren(ShadeNode shadeNode, Map map) {
        String str = Trace.isTagEnabled(4096L) ? "detachChildren" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            Collection<ShadeNode> collectionValues = this.nodes.values();
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            for (Object obj : collectionValues) {
                linkedHashMap.put(((ShadeNode) obj).getView(), obj);
            }
            detachChildren$lambda$5$detachRecursively(linkedHashMap, this, shadeNode, map);
            if (z) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final ShadeNode getNode(NodeSpec nodeSpec) {
        ShadeNode shadeNode = this.nodes.get(nodeSpec.getController());
        if (shadeNode != null) {
            return shadeNode;
        }
        ShadeNode shadeNode2 = new ShadeNode(nodeSpec.getController());
        this.nodes.put(shadeNode2.getController(), shadeNode2);
        return shadeNode2;
    }

    public final String getViewLabel(View view) {
        Object next;
        String label;
        Iterator<T> it = this.nodes.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ShadeNode) next).getView() == view) {
                break;
            }
        }
        ShadeNode shadeNode = (ShadeNode) next;
        return (shadeNode == null || (label = shadeNode.getLabel()) == null) ? view.toString() : label;
    }
}
