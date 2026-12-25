package androidx.compose.ui.semantics;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutInfo;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SemanticsInfo extends LayoutInfo {
    List<SemanticsInfo> getChildrenInfo();

    /* synthetic */ LayoutCoordinates getCoordinates();

    /* synthetic */ Density getDensity();

    /* synthetic */ int getHeight();

    /* synthetic */ LayoutDirection getLayoutDirection();

    /* synthetic */ List getModifierInfo();

    /* synthetic */ LayoutInfo getParentInfo();

    @Override // androidx.compose.ui.layout.LayoutInfo, androidx.compose.ui.semantics.SemanticsInfo
    SemanticsInfo getParentInfo();

    SemanticsConfiguration getSemanticsConfiguration();

    /* synthetic */ int getSemanticsId();

    /* synthetic */ ViewConfiguration getViewConfiguration();

    /* synthetic */ int getWidth();
}
