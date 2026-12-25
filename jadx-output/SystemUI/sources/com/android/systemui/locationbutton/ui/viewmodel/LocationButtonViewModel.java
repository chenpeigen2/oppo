package com.android.systemui.locationbutton.ui.viewmodel;

import androidx.compose.ui.unit.Dp;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.locationbutton.domain.interactor.LocationButtonInteractor;
import com.android.systemui.locationbutton.shared.model.ButtonModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocationButtonViewModel extends HydratedActivatable {
    private final LocationButtonInteractor interactor;
    public final int sessionId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        LocationButtonViewModel create(int i);
    }

    public LocationButtonViewModel(LocationButtonInteractor locationButtonInteractor, int i) {
        super(3, null, false);
        this.interactor = locationButtonInteractor;
        this.sessionId = i;
    }

    public final ButtonViewModel getButtonViewModel() {
        ButtonModel buttonState = this.interactor.getButtonState(this.sessionId);
        if (buttonState == null) {
            return null;
        }
        float fM4514constructorimpl = Dp.m4514constructorimpl(buttonState.getWidth() / buttonState.getDensity());
        float fM4514constructorimpl2 = Dp.m4514constructorimpl(buttonState.getHeight() / buttonState.getDensity());
        float fM4514constructorimpl3 = Dp.m4514constructorimpl(buttonState.getPaddingLeft() / buttonState.getDensity());
        float fM4514constructorimpl4 = Dp.m4514constructorimpl(buttonState.getPaddingTop() / buttonState.getDensity());
        float fM4514constructorimpl5 = Dp.m4514constructorimpl(buttonState.getPaddingRight() / buttonState.getDensity());
        float fM4514constructorimpl6 = Dp.m4514constructorimpl(buttonState.getPaddingBottom() / buttonState.getDensity());
        long jM6059getBackgroundColor0d7_KjU = buttonState.m6059getBackgroundColor0d7_KjU();
        long jM6061getStrokeColor0d7_KjU = buttonState.m6061getStrokeColor0d7_KjU();
        float fM4514constructorimpl7 = Dp.m4514constructorimpl(buttonState.getStrokeWidth() / buttonState.getDensity());
        Float cornerRadius = buttonState.getCornerRadius();
        Dp dpM4512boximpl = cornerRadius != null ? Dp.m4512boximpl(Dp.m4514constructorimpl(cornerRadius.floatValue() / buttonState.getDensity())) : null;
        Float pressedCornerRadius = buttonState.getPressedCornerRadius();
        return new ButtonViewModel(fM4514constructorimpl, fM4514constructorimpl2, fM4514constructorimpl3, fM4514constructorimpl4, fM4514constructorimpl5, fM4514constructorimpl6, jM6059getBackgroundColor0d7_KjU, jM6061getStrokeColor0d7_KjU, fM4514constructorimpl7, dpM4512boximpl, pressedCornerRadius != null ? Dp.m4512boximpl(Dp.m4514constructorimpl(pressedCornerRadius.floatValue() / buttonState.getDensity())) : null, buttonState.m6060getIconTint0d7_KjU(), buttonState.getTextResId(), buttonState.m6062getTextColor0d7_KjU(), buttonState.getConfiguration(), buttonState.getValidationFlags());
    }
}
