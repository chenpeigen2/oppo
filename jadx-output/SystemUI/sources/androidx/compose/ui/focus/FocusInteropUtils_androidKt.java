package androidx.compose.ui.focus;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class FocusInteropUtils_androidKt {
    private static final int[] tempCoordinates = new int[2];
    private static final Rect tempRect = new Rect();

    public static final androidx.compose.ui.geometry.Rect calculateFocusRectRelativeTo(View view, View view2) {
        int[] iArr = tempCoordinates;
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        view2.getLocationInWindow(iArr);
        float f = i - iArr[0];
        float f2 = i2 - iArr[1];
        Rect rect = tempRect;
        view.getFocusedRect(rect);
        int i3 = rect.left;
        return new androidx.compose.ui.geometry.Rect(i3 + f, rect.top + f2, f + i3 + rect.width(), f2 + rect.top + rect.height());
    }

    public static final boolean requestInteropFocus(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !viewGroup.hasFocus()) {
            return viewGroup.requestFocus(num.intValue(), rect);
        }
        if (view instanceof AndroidComposeView) {
            return ((AndroidComposeView) view).requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : viewGroup.requestFocus(num.intValue(), rect);
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, viewGroup.hasFocus() ? viewGroup.findFocus() : null, num.intValue());
        return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    /* renamed from: toAndroidFocusDirection-3ESFkO8, reason: not valid java name */
    public static final Integer m2767toAndroidFocusDirection3ESFkO8(int i) {
        FocusDirection.Companion companion = FocusDirection.Companion;
        if (i == companion.m2766getUpdhqQ8s()) {
            return 33;
        }
        if (i == companion.m2759getDowndhqQ8s()) {
            return Integer.valueOf(AFConstants.DEVICE_BOND_STATE_NONE);
        }
        if (i == companion.m2762getLeftdhqQ8s()) {
            return 17;
        }
        if (i == companion.m2765getRightdhqQ8s()) {
            return 66;
        }
        if (i == companion.m2763getNextdhqQ8s()) {
            return 2;
        }
        return i == companion.m2764getPreviousdhqQ8s() ? 1 : null;
    }

    public static final FocusDirection toFocusDirection(int i) {
        if (i == 1) {
            return FocusDirection.m2757boximpl(FocusDirection.Companion.m2764getPreviousdhqQ8s());
        }
        if (i == 2) {
            return FocusDirection.m2757boximpl(FocusDirection.Companion.m2763getNextdhqQ8s());
        }
        if (i == 17) {
            return FocusDirection.m2757boximpl(FocusDirection.Companion.m2762getLeftdhqQ8s());
        }
        if (i == 33) {
            return FocusDirection.m2757boximpl(FocusDirection.Companion.m2766getUpdhqQ8s());
        }
        if (i == 66) {
            return FocusDirection.m2757boximpl(FocusDirection.Companion.m2765getRightdhqQ8s());
        }
        if (i != 130) {
            return null;
        }
        return FocusDirection.m2757boximpl(FocusDirection.Companion.m2759getDowndhqQ8s());
    }

    /* renamed from: toFocusDirection-ZmokQxo, reason: not valid java name */
    public static final FocusDirection m2768toFocusDirectionZmokQxo(KeyEvent keyEvent) {
        long jM3709getKeyZmokQxo = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent);
        Key.Companion companion = Key.Companion;
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3561getNavigatePreviousEK5gGoQ())) {
            return FocusDirection.m2757boximpl(FocusDirection.Companion.m2764getPreviousdhqQ8s());
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3559getNavigateNextEK5gGoQ())) {
            return FocusDirection.m2757boximpl(FocusDirection.Companion.m2763getNextdhqQ8s());
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3648getTabEK5gGoQ())) {
            return FocusDirection.m2757boximpl(KeyEvent_androidKt.m3715isShiftPressedZmokQxo(keyEvent) ? FocusDirection.Companion.m2764getPreviousdhqQ8s() : FocusDirection.Companion.m2763getNextdhqQ8s());
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3478getDirectionRightEK5gGoQ())) {
            return FocusDirection.m2757boximpl(FocusDirection.Companion.m2765getRightdhqQ8s());
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3477getDirectionLeftEK5gGoQ())) {
            return FocusDirection.m2757boximpl(FocusDirection.Companion.m2762getLeftdhqQ8s());
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3479getDirectionUpEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3600getPageUpEK5gGoQ())) {
            return FocusDirection.m2757boximpl(FocusDirection.Companion.m2766getUpdhqQ8s());
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3474getDirectionDownEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3599getPageDownEK5gGoQ())) {
            return FocusDirection.m2757boximpl(FocusDirection.Companion.m2759getDowndhqQ8s());
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3473getDirectionCenterEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3487getEnterEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3584getNumPadEnterEK5gGoQ())) {
            return FocusDirection.m2757boximpl(FocusDirection.Companion.m2760getEnterdhqQ8s());
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3416getBackEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3490getEscapeEK5gGoQ())) {
            return FocusDirection.m2757boximpl(FocusDirection.Companion.m2761getExitdhqQ8s());
        }
        return null;
    }

    public static final LayoutDirection toLayoutDirection(int i) {
        if (i == 0) {
            return LayoutDirection.Ltr;
        }
        if (i != 1) {
            return null;
        }
        return LayoutDirection.Rtl;
    }
}
