package com.android.systemui.locationbutton.domain.interactor;

import android.app.permissionui.LocationButtonRequest;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.util.Slog;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.ColorKt;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import com.android.internal.graphics.ColorUtils;
import com.android.internal.util.ContrastColorUtil;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.locationbutton.data.repository.LocationButtonRepository;
import com.android.systemui.locationbutton.shared.model.ButtonModel;
import java.lang.invoke.VarHandle;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocationButtonInteractor {
    public static final Companion Companion = new Companion();
    public static final String LOG_TAG = "LocationButton";
    private final Context ctx;
    private final LocationButtonRepository repository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ValidationScope {
        public int validationFlags;

        public final void addValidationFlags(int i) {
            this.validationFlags = i | this.validationFlags;
        }

        public final int getValidationFlags() {
            return this.validationFlags;
        }
    }

    public LocationButtonInteractor(Context context, LocationButtonRepository locationButtonRepository) {
        this.ctx = context;
        this.repository = locationButtonRepository;
    }

    public static Integer getTextResourceId(ValidationScope validationScope, int i) {
        if (i == 0) {
            return null;
        }
        if (i == 1) {
            return Integer.valueOf(R.string.location_button_text_precise_location);
        }
        if (i == 2) {
            return Integer.valueOf(R.string.location_button_text_use_precise_location);
        }
        if (i == 3) {
            return Integer.valueOf(R.string.location_button_text_share_precise_location);
        }
        if (i == 4) {
            return Integer.valueOf(R.string.location_button_text_near_my_precise_location);
        }
        if (i == 5) {
            return Integer.valueOf(R.string.location_button_text_near_your_precise_location);
        }
        Slog.w(LOG_TAG, "Text type " + i + " is not supported. Using no text.");
        validationScope.addValidationFlags(64);
        return null;
    }

    public static float validateCornerRadius(float f) {
        if (f >= 0.0f) {
            return f;
        }
        Slog.w(LOG_TAG, "cornerRadius can't be negative.");
        return 0.0f;
    }

    /* renamed from: validateForegroundColor-32nO9ks, reason: not valid java name */
    public static long m6056validateForegroundColor32nO9ks(ValidationScope validationScope, String str, long j, long j2, int i) {
        int iM3041toArgb8_81llA = ColorKt.m3041toArgb8_81llA(j);
        int iM3041toArgb8_81llA2 = ColorKt.m3041toArgb8_81llA(j2);
        int iEnsureContrast = ContrastColorUtil.ensureContrast(iM3041toArgb8_81llA, iM3041toArgb8_81llA2, 4.5d);
        if (iM3041toArgb8_81llA != iEnsureContrast) {
            String hexString = Integer.toHexString(iM3041toArgb8_81llA);
            String hexString2 = Integer.toHexString(iEnsureContrast);
            String hexString3 = Integer.toHexString(iM3041toArgb8_81llA2);
            StringBuilder sbM = FontRequest$$ExternalSyntheticOutline0.m(str, " color #", hexString, " adjusted to #", hexString2);
            sbM.append(" for contrast against #");
            sbM.append(hexString3);
            Slog.w(LOG_TAG, sbM.toString());
            validationScope.addValidationFlags(i);
        }
        return ColorKt.Color(iEnsureContrast);
    }

    public static int validateHeight(ValidationScope validationScope, int i, float f) {
        int iRoundToInt = MathKt.roundToInt(48.0f * f);
        int iRoundToInt2 = MathKt.roundToInt(136.0f * f);
        if (i < iRoundToInt) {
            Slog.w(LOG_TAG, MutableVectorKt$$ExternalSyntheticOutline0.m("Clamping height up from ", i, iRoundToInt, " to ", " px (min 48dp)"));
            validationScope.addValidationFlags(8);
            return iRoundToInt;
        }
        if (i <= iRoundToInt2) {
            return i;
        }
        Slog.w(LOG_TAG, MutableVectorKt$$ExternalSyntheticOutline0.m("Clamping height down from ", i, iRoundToInt2, " to ", " px (max 136dp)"));
        validationScope.addValidationFlags(8);
        return iRoundToInt2;
    }

    public static int validatePadding(float f, int i) {
        int iRoundToInt = MathKt.roundToInt(4.0f * f);
        int iRoundToInt2 = MathKt.roundToInt(8.0f * f);
        if (i < iRoundToInt) {
            Slog.w(LOG_TAG, MutableVectorKt$$ExternalSyntheticOutline0.m("Clamping padding from ", i, iRoundToInt, " to ", " px (min 4dp)"));
            return iRoundToInt;
        }
        if (i <= iRoundToInt2) {
            return i;
        }
        Slog.w(LOG_TAG, MutableVectorKt$$ExternalSyntheticOutline0.m("Clamping padding from ", i, iRoundToInt2, " to ", " px (max 8dp)"));
        return iRoundToInt2;
    }

    public static int validateStrokeWidth(ValidationScope validationScope, int i, float f) {
        if (i < 0) {
            Slog.w(LOG_TAG, "strokeWidth can't be negative.");
            return 0;
        }
        int iRoundToInt = MathKt.roundToInt(3.0f * f);
        if (i <= iRoundToInt) {
            return i;
        }
        Slog.w(LOG_TAG, MutableVectorKt$$ExternalSyntheticOutline0.m("Clamping strokeWidth from ", i, iRoundToInt, " to ", " px (max 3dp)"));
        validationScope.addValidationFlags(32);
        return iRoundToInt;
    }

    public static int validateWidth(ValidationScope validationScope, int i, float f) {
        int iRoundToInt = MathKt.roundToInt(48.0f * f);
        if (i >= iRoundToInt) {
            return i;
        }
        Slog.w(LOG_TAG, MutableVectorKt$$ExternalSyntheticOutline0.m("Clamping width up from ", i, iRoundToInt, " to ", " px (min 48dp)"));
        validationScope.addValidationFlags(4);
        return iRoundToInt;
    }

    public final void clearRepositoryState() {
        this.repository.clear();
    }

    public final ButtonModel getButtonState(int i) {
        return this.repository.getButtonState(i);
    }

    public final void removeButtonState(int i) {
        this.repository.removeButtonState(i);
    }

    public final void setBackgroundColor(int i, int i2) {
        LocationButtonRepository locationButtonRepository = this.repository;
        LocationButtonInteractor$$ExternalSyntheticLambda2 locationButtonInteractor$$ExternalSyntheticLambda2 = new LocationButtonInteractor$$ExternalSyntheticLambda2(1);
        locationButtonInteractor$$ExternalSyntheticLambda2.f$0 = this;
        locationButtonInteractor$$ExternalSyntheticLambda2.f$1 = i2;
        VarHandle.storeStoreFence();
        locationButtonRepository.updateButtonState(i, locationButtonInteractor$$ExternalSyntheticLambda2);
    }

    public final void setButtonState(int i, LocationButtonRequest locationButtonRequest, float f) {
        long jColor;
        ValidationScope validationScope = new ValidationScope();
        int backgroundColor = locationButtonRequest.hasBackgroundColor() ? locationButtonRequest.getBackgroundColor() : Utils.getColorAttrDefaultColor(android.R.^attr-private.clickColor, 0, this.ctx);
        if (Color.alpha(backgroundColor) != 255) {
            validationScope.addValidationFlags(128);
            jColor = ColorKt.Color(ColorUtils.setAlphaComponent(backgroundColor, 255));
        } else {
            jColor = ColorKt.Color(backgroundColor);
        }
        long j = jColor;
        long jM6056validateForegroundColor32nO9ks = m6056validateForegroundColor32nO9ks(validationScope, "Text color", ColorKt.Color(locationButtonRequest.hasTextColor() ? locationButtonRequest.getTextColor() : Utils.getColorAttrDefaultColor(android.R.^attr-private.pointerIconZoomOut, 0, this.ctx)), j, 1);
        long jM6056validateForegroundColor32nO9ks2 = m6056validateForegroundColor32nO9ks(validationScope, "Icon tint", ColorKt.Color(locationButtonRequest.hasIconTint() ? locationButtonRequest.getIconTint() : Utils.getColorAttrDefaultColor(android.R.^attr-private.pointerIconZoomOut, 0, this.ctx)), j, 2);
        long jColor2 = locationButtonRequest.hasStrokeColor() ? ColorKt.Color(locationButtonRequest.getStrokeColor()) : j;
        int iValidateWidth = validateWidth(validationScope, locationButtonRequest.getWidth(), f);
        int iValidateHeight = validateHeight(validationScope, locationButtonRequest.getHeight(), f);
        int iRoundToInt = MathKt.roundToInt(4.0f * f);
        int iValidatePadding = locationButtonRequest.hasPaddingLeft() ? validatePadding(f, locationButtonRequest.getPaddingLeft()) : iRoundToInt;
        int iValidatePadding2 = locationButtonRequest.hasPaddingTop() ? validatePadding(f, locationButtonRequest.getPaddingTop()) : iRoundToInt;
        int iValidatePadding3 = locationButtonRequest.hasPaddingRight() ? validatePadding(f, locationButtonRequest.getPaddingRight()) : iRoundToInt;
        if (locationButtonRequest.hasPaddingBottom()) {
            iRoundToInt = validatePadding(f, locationButtonRequest.getPaddingBottom());
        }
        int iValidateStrokeWidth = locationButtonRequest.hasStrokeWidth() ? validateStrokeWidth(validationScope, locationButtonRequest.getStrokeWidth(), f) : 0;
        Float fValueOf = locationButtonRequest.hasCornerRadius() ? Float.valueOf(validateCornerRadius(locationButtonRequest.getCornerRadius())) : null;
        Float fValueOf2 = locationButtonRequest.hasPressedCornerRadius() ? Float.valueOf(validateCornerRadius(locationButtonRequest.getPressedCornerRadius())) : null;
        int textType = locationButtonRequest.hasTextType() ? locationButtonRequest.getTextType() : 0;
        this.repository.setButtonState(i, new ButtonModel(iValidateWidth, iValidateHeight, iValidatePadding, iValidatePadding2, iValidatePadding3, iRoundToInt, j, jColor2, iValidateStrokeWidth, fValueOf, fValueOf2, jM6056validateForegroundColor32nO9ks2, getTextResourceId(validationScope, textType), jM6056validateForegroundColor32nO9ks, locationButtonRequest.getConfiguration(), f, textType, validationScope.getValidationFlags()));
    }

    public final void setConfiguration(int i, Configuration configuration, float f) {
        LocationButtonRepository locationButtonRepository = this.repository;
        LocationButtonInteractor$$ExternalSyntheticLambda0 locationButtonInteractor$$ExternalSyntheticLambda0 = new LocationButtonInteractor$$ExternalSyntheticLambda0();
        locationButtonInteractor$$ExternalSyntheticLambda0.f$0 = this;
        locationButtonInteractor$$ExternalSyntheticLambda0.f$1 = f;
        locationButtonInteractor$$ExternalSyntheticLambda0.f$2 = configuration;
        VarHandle.storeStoreFence();
        locationButtonRepository.updateButtonState(i, locationButtonInteractor$$ExternalSyntheticLambda0);
    }

    public final void setCornerRadius(float f, int i) {
        LocationButtonRepository locationButtonRepository = this.repository;
        LocationButtonInteractor$$ExternalSyntheticLambda5 locationButtonInteractor$$ExternalSyntheticLambda5 = new LocationButtonInteractor$$ExternalSyntheticLambda5(1);
        locationButtonInteractor$$ExternalSyntheticLambda5.f$0 = this;
        locationButtonInteractor$$ExternalSyntheticLambda5.f$1 = f;
        VarHandle.storeStoreFence();
        locationButtonRepository.updateButtonState(i, locationButtonInteractor$$ExternalSyntheticLambda5);
    }

    public final void setIconTint(int i, int i2) {
        LocationButtonRepository locationButtonRepository = this.repository;
        LocationButtonInteractor$$ExternalSyntheticLambda2 locationButtonInteractor$$ExternalSyntheticLambda2 = new LocationButtonInteractor$$ExternalSyntheticLambda2(2);
        locationButtonInteractor$$ExternalSyntheticLambda2.f$0 = this;
        locationButtonInteractor$$ExternalSyntheticLambda2.f$1 = i2;
        VarHandle.storeStoreFence();
        locationButtonRepository.updateButtonState(i, locationButtonInteractor$$ExternalSyntheticLambda2);
    }

    public final void setPadding(int i, int i2, int i3, int i4, int i5) {
        ButtonModel buttonState = this.repository.getButtonState(i);
        if (buttonState == null) {
            Slog.e(LOG_TAG, "Cannot setPadding: No state found for session " + i);
            return;
        }
        LocationButtonRepository locationButtonRepository = this.repository;
        LocationButtonInteractor$$ExternalSyntheticLambda3 locationButtonInteractor$$ExternalSyntheticLambda3 = new LocationButtonInteractor$$ExternalSyntheticLambda3();
        locationButtonInteractor$$ExternalSyntheticLambda3.f$0 = this;
        locationButtonInteractor$$ExternalSyntheticLambda3.f$1 = i2;
        locationButtonInteractor$$ExternalSyntheticLambda3.f$2 = buttonState;
        locationButtonInteractor$$ExternalSyntheticLambda3.f$3 = i3;
        locationButtonInteractor$$ExternalSyntheticLambda3.f$4 = i4;
        locationButtonInteractor$$ExternalSyntheticLambda3.f$5 = i5;
        VarHandle.storeStoreFence();
        locationButtonRepository.updateButtonState(i, locationButtonInteractor$$ExternalSyntheticLambda3);
    }

    public final void setPressedCornerRadius(float f, int i) {
        LocationButtonRepository locationButtonRepository = this.repository;
        LocationButtonInteractor$$ExternalSyntheticLambda5 locationButtonInteractor$$ExternalSyntheticLambda5 = new LocationButtonInteractor$$ExternalSyntheticLambda5(0);
        locationButtonInteractor$$ExternalSyntheticLambda5.f$0 = this;
        locationButtonInteractor$$ExternalSyntheticLambda5.f$1 = f;
        VarHandle.storeStoreFence();
        locationButtonRepository.updateButtonState(i, locationButtonInteractor$$ExternalSyntheticLambda5);
    }

    public final void setSize(int i, int i2, int i3) {
        LocationButtonRepository locationButtonRepository = this.repository;
        LocationButtonInteractor$$ExternalSyntheticLambda1 locationButtonInteractor$$ExternalSyntheticLambda1 = new LocationButtonInteractor$$ExternalSyntheticLambda1();
        locationButtonInteractor$$ExternalSyntheticLambda1.f$0 = this;
        locationButtonInteractor$$ExternalSyntheticLambda1.f$1 = i2;
        locationButtonInteractor$$ExternalSyntheticLambda1.f$2 = i3;
        VarHandle.storeStoreFence();
        locationButtonRepository.updateButtonState(i, locationButtonInteractor$$ExternalSyntheticLambda1);
    }

    public final void setStrokeColor(int i, int i2) {
        LocationButtonRepository locationButtonRepository = this.repository;
        LocationButtonInteractor$$ExternalSyntheticLambda4 locationButtonInteractor$$ExternalSyntheticLambda4 = new LocationButtonInteractor$$ExternalSyntheticLambda4();
        locationButtonInteractor$$ExternalSyntheticLambda4.f$0 = i2;
        VarHandle.storeStoreFence();
        locationButtonRepository.updateButtonState(i, locationButtonInteractor$$ExternalSyntheticLambda4);
    }

    public final void setStrokeWidth(int i, int i2) {
        LocationButtonRepository locationButtonRepository = this.repository;
        LocationButtonInteractor$$ExternalSyntheticLambda2 locationButtonInteractor$$ExternalSyntheticLambda2 = new LocationButtonInteractor$$ExternalSyntheticLambda2(0);
        locationButtonInteractor$$ExternalSyntheticLambda2.f$0 = this;
        locationButtonInteractor$$ExternalSyntheticLambda2.f$1 = i2;
        VarHandle.storeStoreFence();
        locationButtonRepository.updateButtonState(i, locationButtonInteractor$$ExternalSyntheticLambda2);
    }

    public final void setTextColor(int i, int i2) {
        LocationButtonRepository locationButtonRepository = this.repository;
        LocationButtonInteractor$$ExternalSyntheticLambda2 locationButtonInteractor$$ExternalSyntheticLambda2 = new LocationButtonInteractor$$ExternalSyntheticLambda2(4);
        locationButtonInteractor$$ExternalSyntheticLambda2.f$0 = this;
        locationButtonInteractor$$ExternalSyntheticLambda2.f$1 = i2;
        VarHandle.storeStoreFence();
        locationButtonRepository.updateButtonState(i, locationButtonInteractor$$ExternalSyntheticLambda2);
    }

    public final void setTextType(int i, int i2) {
        LocationButtonRepository locationButtonRepository = this.repository;
        LocationButtonInteractor$$ExternalSyntheticLambda2 locationButtonInteractor$$ExternalSyntheticLambda2 = new LocationButtonInteractor$$ExternalSyntheticLambda2(3);
        locationButtonInteractor$$ExternalSyntheticLambda2.f$0 = this;
        locationButtonInteractor$$ExternalSyntheticLambda2.f$1 = i2;
        VarHandle.storeStoreFence();
        locationButtonRepository.updateButtonState(i, locationButtonInteractor$$ExternalSyntheticLambda2);
    }
}
