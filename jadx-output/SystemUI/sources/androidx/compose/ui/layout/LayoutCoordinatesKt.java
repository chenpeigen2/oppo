package androidx.compose.ui.layout;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.NodeCoordinator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class LayoutCoordinatesKt {
    public static final Rect boundsInParent(LayoutCoordinates layoutCoordinates) {
        Rect rectLocalBoundingBoxOf;
        LayoutCoordinates parentLayoutCoordinates = layoutCoordinates.getParentLayoutCoordinates();
        return (parentLayoutCoordinates == null || (rectLocalBoundingBoxOf = parentLayoutCoordinates.localBoundingBoxOf(layoutCoordinates, true)) == null) ? new Rect(0.0f, 0.0f, (int) (layoutCoordinates.mo3828getSizeYbymL2g() >> 32), (int) (layoutCoordinates.mo3828getSizeYbymL2g() & 4294967295L)) : rectLocalBoundingBoxOf;
    }

    public static final Rect boundsInRoot(LayoutCoordinates layoutCoordinates) {
        return findRootCoordinates(layoutCoordinates).localBoundingBoxOf(layoutCoordinates, true);
    }

    public static final Rect boundsInWindow(LayoutCoordinates layoutCoordinates, boolean z) {
        LayoutCoordinates layoutCoordinatesFindRootCoordinates = findRootCoordinates(layoutCoordinates);
        float fMo3828getSizeYbymL2g = (int) (layoutCoordinatesFindRootCoordinates.mo3828getSizeYbymL2g() >> 32);
        float fMo3828getSizeYbymL2g2 = (int) (layoutCoordinatesFindRootCoordinates.mo3828getSizeYbymL2g() & 4294967295L);
        Rect rectLocalBoundingBoxOf = layoutCoordinatesFindRootCoordinates.localBoundingBoxOf(layoutCoordinates, z);
        float left = rectLocalBoundingBoxOf.getLeft();
        if (z) {
            if (left < 0.0f) {
                left = 0.0f;
            }
            if (left > fMo3828getSizeYbymL2g) {
                left = fMo3828getSizeYbymL2g;
            }
        }
        float top = rectLocalBoundingBoxOf.getTop();
        if (z) {
            if (top < 0.0f) {
                top = 0.0f;
            }
            if (top > fMo3828getSizeYbymL2g2) {
                top = fMo3828getSizeYbymL2g2;
            }
        }
        if (z) {
            float right = rectLocalBoundingBoxOf.getRight();
            if (right < 0.0f) {
                right = 0.0f;
            }
            if (right <= fMo3828getSizeYbymL2g) {
                fMo3828getSizeYbymL2g = right;
            }
        } else {
            fMo3828getSizeYbymL2g = rectLocalBoundingBoxOf.getRight();
        }
        if (z) {
            float bottom = rectLocalBoundingBoxOf.getBottom();
            float f = bottom >= 0.0f ? bottom : 0.0f;
            if (f <= fMo3828getSizeYbymL2g2) {
                fMo3828getSizeYbymL2g2 = f;
            }
        } else {
            fMo3828getSizeYbymL2g2 = rectLocalBoundingBoxOf.getBottom();
        }
        if (left == fMo3828getSizeYbymL2g || top == fMo3828getSizeYbymL2g2) {
            return Rect.Companion.getZero();
        }
        long jMo3833localToWindowMKHz9U = layoutCoordinatesFindRootCoordinates.mo3833localToWindowMKHz9U((Float.floatToRawIntBits(left) << 32) | (Float.floatToRawIntBits(top) & 4294967295L));
        long jMo3833localToWindowMKHz9U2 = layoutCoordinatesFindRootCoordinates.mo3833localToWindowMKHz9U((Float.floatToRawIntBits(fMo3828getSizeYbymL2g) << 32) | (Float.floatToRawIntBits(top) & 4294967295L));
        long jMo3833localToWindowMKHz9U3 = layoutCoordinatesFindRootCoordinates.mo3833localToWindowMKHz9U((Float.floatToRawIntBits(fMo3828getSizeYbymL2g) << 32) | (Float.floatToRawIntBits(fMo3828getSizeYbymL2g2) & 4294967295L));
        long jMo3833localToWindowMKHz9U4 = layoutCoordinatesFindRootCoordinates.mo3833localToWindowMKHz9U((Float.floatToRawIntBits(fMo3828getSizeYbymL2g2) & 4294967295L) | (Float.floatToRawIntBits(left) << 32));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo3833localToWindowMKHz9U >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo3833localToWindowMKHz9U2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jMo3833localToWindowMKHz9U4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jMo3833localToWindowMKHz9U3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jMo3833localToWindowMKHz9U & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jMo3833localToWindowMKHz9U2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jMo3833localToWindowMKHz9U4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jMo3833localToWindowMKHz9U3 & 4294967295L));
        return new Rect(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static final LayoutCoordinates findRootCoordinates(LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates layoutCoordinates2;
        LayoutCoordinates parentLayoutCoordinates = layoutCoordinates.getParentLayoutCoordinates();
        while (true) {
            LayoutCoordinates layoutCoordinates3 = parentLayoutCoordinates;
            layoutCoordinates2 = layoutCoordinates;
            layoutCoordinates = layoutCoordinates3;
            if (layoutCoordinates == null) {
                break;
            }
            parentLayoutCoordinates = layoutCoordinates.getParentLayoutCoordinates();
        }
        NodeCoordinator nodeCoordinator = layoutCoordinates2 instanceof NodeCoordinator ? (NodeCoordinator) layoutCoordinates2 : null;
        if (nodeCoordinator == null) {
            return layoutCoordinates2;
        }
        NodeCoordinator wrappedBy$ui = nodeCoordinator.getWrappedBy$ui();
        while (true) {
            NodeCoordinator nodeCoordinator2 = wrappedBy$ui;
            NodeCoordinator nodeCoordinator3 = nodeCoordinator;
            nodeCoordinator = nodeCoordinator2;
            if (nodeCoordinator == null) {
                return nodeCoordinator3;
            }
            wrappedBy$ui = nodeCoordinator.getWrappedBy$ui();
        }
    }

    public static final long positionInParent(LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates parentLayoutCoordinates = layoutCoordinates.getParentLayoutCoordinates();
        return parentLayoutCoordinates != null ? parentLayoutCoordinates.mo3829localPositionOfR5De75A(layoutCoordinates, Offset.Companion.m2843getZeroF1C5BW0()) : Offset.Companion.m2843getZeroF1C5BW0();
    }

    public static final long positionInRoot(LayoutCoordinates layoutCoordinates) {
        return layoutCoordinates.mo3831localToRootMKHz9U(Offset.Companion.m2843getZeroF1C5BW0());
    }

    public static final long positionInWindow(LayoutCoordinates layoutCoordinates) {
        return layoutCoordinates.mo3833localToWindowMKHz9U(Offset.Companion.m2843getZeroF1C5BW0());
    }

    public static final long positionOnScreen(LayoutCoordinates layoutCoordinates) {
        return layoutCoordinates.mo3832localToScreenMKHz9U(Offset.Companion.m2843getZeroF1C5BW0());
    }
}
