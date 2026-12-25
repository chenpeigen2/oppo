package androidx.window.layout.adapter.extensions;

import android.content.Context;
import android.graphics.Rect;
import androidx.window.core.Bounds;
import androidx.window.core.ExtensionsUtil;
import androidx.window.extensions.layout.DisplayFoldFeature;
import androidx.window.extensions.layout.SupportedWindowFeatures;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.HardwareFoldingFeature;
import androidx.window.layout.SupportedPosture;
import androidx.window.layout.WindowLayoutInfo;
import androidx.window.layout.WindowMetrics;
import androidx.window.layout.WindowMetricsCalculatorCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ExtensionsWindowLayoutInfoAdapter {
    public static final ExtensionsWindowLayoutInfoAdapter INSTANCE = new ExtensionsWindowLayoutInfoAdapter();

    private ExtensionsWindowLayoutInfoAdapter() {
    }

    public final FoldingFeature translate$window(WindowMetrics windowMetrics, androidx.window.extensions.layout.FoldingFeature foldingFeature) {
        HardwareFoldingFeature.Type fold;
        FoldingFeature.State state;
        int type = foldingFeature.getType();
        if (type == 1) {
            fold = HardwareFoldingFeature.Type.Companion.getFOLD();
        } else {
            if (type != 2) {
                return null;
            }
            fold = HardwareFoldingFeature.Type.Companion.getHINGE();
        }
        int state2 = foldingFeature.getState();
        if (state2 == 1) {
            state = FoldingFeature.State.FLAT;
        } else {
            if (state2 != 2) {
                return null;
            }
            state = FoldingFeature.State.HALF_OPENED;
        }
        Bounds bounds = new Bounds(foldingFeature.getBounds());
        Rect bounds2 = windowMetrics.getBounds();
        if (!(bounds.getHeight() == 0 && bounds.getWidth() == 0) && ((bounds.getWidth() == bounds2.width() || bounds.getHeight() == bounds2.height()) && ((bounds.getWidth() >= bounds2.width() || bounds.getHeight() >= bounds2.height()) && !(bounds.getWidth() == bounds2.width() && bounds.getHeight() == bounds2.height())))) {
            return new HardwareFoldingFeature(new Bounds(foldingFeature.getBounds()), fold, state);
        }
        return null;
    }

    public final WindowLayoutInfo translate$window(Context context, androidx.window.extensions.layout.WindowLayoutInfo windowLayoutInfo) {
        return translate$window(new WindowMetricsCalculatorCompat(0).computeCurrentWindowMetrics(context), windowLayoutInfo);
    }

    public final WindowLayoutInfo translate$window(WindowMetrics windowMetrics, androidx.window.extensions.layout.WindowLayoutInfo windowLayoutInfo) {
        List<androidx.window.extensions.layout.FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        ArrayList arrayList = new ArrayList();
        for (androidx.window.extensions.layout.FoldingFeature foldingFeature : displayFeatures) {
            FoldingFeature foldingFeatureTranslate$window = foldingFeature instanceof androidx.window.extensions.layout.FoldingFeature ? INSTANCE.translate$window(windowMetrics, foldingFeature) : null;
            if (foldingFeatureTranslate$window != null) {
                arrayList.add(foldingFeatureTranslate$window);
            }
        }
        int engagementModeFlags = ExtensionsUtil.INSTANCE.getSafeVendorApiLevel() >= 10 ? windowLayoutInfo.getEngagementModeFlags() : 3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if ((engagementModeFlags & 1) != 0) {
            linkedHashSet.add(WindowLayoutInfo.EngagementMode.VISUALS_ON);
        }
        if ((engagementModeFlags & 2) != 0) {
            linkedHashSet.add(WindowLayoutInfo.EngagementMode.AUDIO_ON);
        }
        return new WindowLayoutInfo(arrayList, CollectionsKt___CollectionsKt.toSet(linkedHashSet));
    }

    public final List<SupportedPosture> translate$window(SupportedWindowFeatures supportedWindowFeatures) {
        List displayFoldFeatures = supportedWindowFeatures.getDisplayFoldFeatures();
        if (!(displayFoldFeatures instanceof Collection) || !displayFoldFeatures.isEmpty()) {
            Iterator it = displayFoldFeatures.iterator();
            while (it.hasNext()) {
                if (((DisplayFoldFeature) it.next()).hasProperties(new int[]{1})) {
                    return CollectionsKt__CollectionsJVMKt.listOf(SupportedPosture.TABLETOP);
                }
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
