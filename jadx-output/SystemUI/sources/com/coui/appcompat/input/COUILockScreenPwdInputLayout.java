package com.coui.appcompat.input;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.input.LightEffectHelper;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.input.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUILockScreenPwdInputLayout extends ConstraintLayout {
    public boolean mAllowNext;
    public final int mBorderLineColor;
    public Paint mBorderPaint;
    public final float mButtonBorderWidth;
    public COUIPressFeedbackHelper mButtonScaleHelper;
    public final Paint mClipPaint;
    public RadialGradient mGradient;
    public final int mInnerGradientColor1;
    public final int mInnerGradientColor2;
    public Bitmap mInnerShadowBitmap;
    public InnerShadowHelper mInnerShadowHelper;
    public Matrix mInnerShadowMatrix;
    public final COUILockScreenPwdInputView mInputView;
    public final Path mInputViewPath;
    public float mLightEffectAlpha;
    public LightEffectHelper mLightEffectHelper;
    public final Path mLightEffectPath;
    public float mLightShaderRadius;
    public final int mLowerInnerShadowColor;
    public final ImageView mNextIcon;
    public NextIconCheckListener mNextIconCheckListener;
    public final Path mNextIconPath;
    public float mNextIconRadius;
    public COUIInputView.OnEditTextChangeListener mOnEditTextChangeListener;
    public final Rect mOplusOutLineRect;
    public OplusOutlineAdapter mOplusOutline;
    public final int mOuterGradientColor1;
    public final int mOuterGradientColor2;
    public final int mOuterGradientColor3;
    public boolean mRefreshLightEffectPath;
    public final int mScenesMode;
    public final int mUpperInnerShadowColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.input.COUILockScreenPwdInputLayout$1, reason: invalid class name */
    public final class AnonymousClass1 extends ViewOutlineProvider {
        public AnonymousClass1() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            Outline outline2;
            if (RoundCornerUtil.getSmoothStyleType() != 1) {
                outline.setRoundRect(0, 0, (int) (view.getScaleX() * view.getWidth()), (int) (view.getScaleY() * view.getHeight()), (view.getScaleY() * view.getHeight()) / 2.0f);
                outline2 = outline;
            } else {
                COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = COUILockScreenPwdInputLayout.this;
                if (cOUILockScreenPwdInputLayout.mOplusOutline == null) {
                    outline2 = outline;
                    cOUILockScreenPwdInputLayout.mOplusOutline = new OplusOutlineAdapter(outline2, 1);
                } else {
                    outline2 = outline;
                }
                COUILockScreenPwdInputLayout.this.mOplusOutLineRect.set(0, 0, (int) (view.getScaleX() * view.getWidth()), (int) (view.getScaleY() * view.getHeight()));
                float scaleY = (view.getScaleY() * view.getHeight()) / 2.0f;
                COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout2 = COUILockScreenPwdInputLayout.this;
                cOUILockScreenPwdInputLayout2.mOplusOutline.setSmoothRoundRect(cOUILockScreenPwdInputLayout2.mOplusOutLineRect, scaleY);
            }
            outline2.setRoundRect(0, 0, (int) (view.getScaleX() * view.getWidth()), (int) (view.getScaleY() * view.getHeight()), (view.getScaleY() * view.getHeight()) / 2.0f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.input.COUILockScreenPwdInputLayout$2, reason: invalid class name */
    public final class AnonymousClass2 implements LightEffectHelper.LightEffectHelperCallback {
        public /* synthetic */ COUILockScreenPwdInputLayout this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.input.COUILockScreenPwdInputLayout$3, reason: invalid class name */
    public final class AnonymousClass3 implements COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback {
        public /* synthetic */ COUILockScreenPwdInputLayout this$0;

        @Override // com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback
        public /* bridge */ /* synthetic */ int getTargetHeight() {
            return super.getTargetHeight();
        }

        @Override // com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback
        public /* bridge */ /* synthetic */ int getTargetWidth() {
            return super.getTargetWidth();
        }

        @Override // com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback
        public final void onScaleUpdate(float f) {
            ImageView imageView;
            COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = this.this$0;
            if (cOUILockScreenPwdInputLayout.mScenesMode == 1 && cOUILockScreenPwdInputLayout.mNextIcon.getVisibility() == 0 && UIUtil.confirmLevelAnim(AnimLevel.MID_END) && (imageView = cOUILockScreenPwdInputLayout.mNextIcon) != null) {
                imageView.setOutlineProvider(cOUILockScreenPwdInputLayout.new AnonymousClass1());
                cOUILockScreenPwdInputLayout.mNextIcon.setClipToOutline(true);
            }
            cOUILockScreenPwdInputLayout.invalidate();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface NextIconCheckListener {
        void checkedPwd();
    }

    public COUILockScreenPwdInputLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mLightEffectPath = new Path();
        this.mInputViewPath = new Path();
        this.mNextIconPath = new Path();
        this.mOplusOutLineRect = new Rect();
        this.mClipPaint = new Paint(1);
        this.mScenesMode = 0;
        this.mAllowNext = false;
        this.mRefreshLightEffectPath = true;
        this.mBorderLineColor = 0;
        this.mLightEffectAlpha = 0.0f;
        LayoutInflater.from(getContext()).inflate(getLayoutResId(), (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILockScreenPwdInputLayout, i, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        int i2 = typedArrayObtainStyledAttributes.getInt(1, 0);
        int i3 = typedArrayObtainStyledAttributes.getInt(3, 2);
        this.mScenesMode = typedArrayObtainStyledAttributes.getInt(4, 0);
        int i4 = typedArrayObtainStyledAttributes.getInt(2, 6);
        typedArrayObtainStyledAttributes.recycle();
        final COUILockScreenPwdInputView cOUILockScreenPwdInputView = (COUILockScreenPwdInputView) findViewById(R.id.coui_lock_screen_pwd_input_view);
        this.mInputView = cOUILockScreenPwdInputView;
        cOUILockScreenPwdInputView.mScenesMode = this.mScenesMode;
        cOUILockScreenPwdInputView.lazyInit(cOUILockScreenPwdInputView.getContext(), attributeSet);
        cOUILockScreenPwdInputView.getResources().getDimensionPixelOffset(R.dimen.coui_input_lock_screen_pwd_setting_width);
        cOUILockScreenPwdInputView.mLockScreenPwdCard = cOUILockScreenPwdInputView.findViewById(R.id.lock_screen_pwd_card);
        cOUILockScreenPwdInputView.getEditText().setVerticalScrollBarEnabled(false);
        COUIChangeTextUtil.adaptFontSize(cOUILockScreenPwdInputView.getEditText(), 3);
        Resources resources = cOUILockScreenPwdInputView.getContext().getResources();
        cOUILockScreenPwdInputView.mBorderLineColor = resources.getColor(R.color.coui_input_lock_screen_border_color);
        cOUILockScreenPwdInputView.mButtonBorderWidth = resources.getDimension(R.dimen.coui_input_lock_screen_border_width);
        cOUILockScreenPwdInputView.mUpperInnerShadowColor = resources.getColor(R.color.coui_input_lock_screen_upper_inner_shadow_color);
        cOUILockScreenPwdInputView.mLowerInnerShadowColor = resources.getColor(R.color.coui_input_lock_screen_lower_inner_shadow_color);
        cOUILockScreenPwdInputView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.input.COUILockScreenPwdInputView.1
            public AnonymousClass1() {
            }

            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                if (RoundCornerUtil.getSmoothStyleType() != 1) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), view.getHeight() / 2.0f);
                    return;
                }
                COUILockScreenPwdInputView cOUILockScreenPwdInputView2 = COUILockScreenPwdInputView.this;
                if (cOUILockScreenPwdInputView2.mOplusOutline == null) {
                    cOUILockScreenPwdInputView2.mOplusOutline = new OplusOutlineAdapter(outline, 1);
                }
                COUILockScreenPwdInputView.this.mOplusOutLineRect.set(0, 0, view.getWidth(), view.getHeight());
                float scaleY = (view.getScaleY() * view.getHeight()) / 2.0f;
                COUILockScreenPwdInputView cOUILockScreenPwdInputView3 = COUILockScreenPwdInputView.this;
                cOUILockScreenPwdInputView3.mOplusOutline.setSmoothRoundRect(cOUILockScreenPwdInputView3.mOplusOutLineRect, scaleY);
            }
        });
        cOUILockScreenPwdInputView.setClipToOutline(true);
        this.mInputView.setInputType(i3);
        this.mInputView.setEnableInputCount(z);
        this.mNextIcon = (ImageView) findViewById(R.id.iv_intput_next);
        Resources resources2 = context.getResources();
        this.mBorderLineColor = resources2.getColor(R.color.coui_input_lock_screen_border_color);
        this.mButtonBorderWidth = resources2.getDimension(R.dimen.coui_input_lock_screen_border_width);
        this.mLightShaderRadius = resources2.getDimensionPixelOffset(R.dimen.coui_input_lock_screen_light_shader_radius);
        this.mUpperInnerShadowColor = resources2.getColor(R.color.coui_input_lock_screen_upper_inner_shadow_color);
        this.mLowerInnerShadowColor = resources2.getColor(R.color.coui_input_lock_screen_lower_inner_shadow_color);
        this.mOuterGradientColor1 = resources2.getColor(R.color.coui_input_lock_screen_outer_gradient_color_1);
        this.mOuterGradientColor2 = resources2.getColor(R.color.coui_input_lock_screen_outer_gradient_color_2);
        this.mOuterGradientColor3 = resources2.getColor(R.color.coui_input_lock_screen_outer_gradient_color_3);
        this.mInnerGradientColor1 = resources2.getColor(R.color.coui_input_lock_screen_inner_gradient_color_1);
        this.mInnerGradientColor2 = resources2.getColor(R.color.coui_input_lock_screen_inner_gradient_color_2);
        if (i2 <= 0 || i4 <= 0 || i2 <= i4) {
            this.mInputView.setMaxCount(16);
            this.mInputView.setMinInputCount(6);
        } else {
            this.mInputView.setMaxCount(i2);
            this.mInputView.setMinInputCount(i4);
        }
        ImageView imageView = this.mNextIcon;
        COUILockScreenPwdInputLayout$$ExternalSyntheticLambda0 cOUILockScreenPwdInputLayout$$ExternalSyntheticLambda0 = new COUILockScreenPwdInputLayout$$ExternalSyntheticLambda0();
        cOUILockScreenPwdInputLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        imageView.setOnClickListener(cOUILockScreenPwdInputLayout$$ExternalSyntheticLambda0);
        int i5 = this.mScenesMode;
        AnimLevel animLevel = AnimLevel.MID_END;
        if (i5 == 1 && UIUtil.confirmLevelAnim(animLevel)) {
            ImageView imageView2 = this.mNextIcon;
            COUILockScreenPwdInputLayout$$ExternalSyntheticLambda1 cOUILockScreenPwdInputLayout$$ExternalSyntheticLambda1 = new COUILockScreenPwdInputLayout$$ExternalSyntheticLambda1();
            cOUILockScreenPwdInputLayout$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            imageView2.setOnTouchListener(cOUILockScreenPwdInputLayout$$ExternalSyntheticLambda1);
        }
        COUILockScreenPwdInputView cOUILockScreenPwdInputView2 = this.mInputView;
        COUILockScreenPwdInputLayout$$ExternalSyntheticLambda2 cOUILockScreenPwdInputLayout$$ExternalSyntheticLambda2 = new COUILockScreenPwdInputLayout$$ExternalSyntheticLambda2();
        cOUILockScreenPwdInputLayout$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        cOUILockScreenPwdInputView2.setOnEditTextChangeListener(cOUILockScreenPwdInputLayout$$ExternalSyntheticLambda2);
        if (this.mScenesMode == 1) {
            ImageView imageView3 = this.mNextIcon;
            if (imageView3 != null) {
                imageView3.setOutlineProvider(new AnonymousClass1());
                this.mNextIcon.setClipToOutline(true);
            }
            boolean zConfirmLevelAnim = UIUtil.confirmLevelAnim(animLevel);
            ImageView imageView4 = this.mNextIcon;
            if (zConfirmLevelAnim) {
                imageView4.setBackgroundColor(0);
                this.mInputView.setBackgroundColor(0);
            } else {
                imageView4.setBackgroundColor(getContext().getColor(R.color.coui_input_lock_screen_pwd_view_bg_color_desktop));
                this.mInputView.setBackgroundColor(context.getColor(R.color.coui_input_lock_screen_pwd_view_bg_color_desktop));
            }
            ((CheckBox) this.mInputView.findViewById(R.id.checkbox_password)).setButtonDrawable(R.drawable.coui_edittext_password_icon_desktop);
            this.mInputView.getEditText().setTextColor(getResources().getColor(R.color.coui_input_lock_screen_pwd_view_edittext_text_color_desktop, context.getTheme()));
            this.mInputView.getEditText().setEditTextColor(getResources().getColor(R.color.coui_input_lock_screen_pwd_view_edittext_text_color_desktop, context.getTheme()));
            this.mNextIcon.setImageResource(R.drawable.coui_input_lock_screen_pwd_next_desktop_src);
        } else {
            this.mInputView.setBackgroundColor(COUIContextUtil.getAttrColor(context, R.attr.couiColorCard));
        }
        COUILockScreenPwdInputView cOUILockScreenPwdInputView3 = this.mInputView;
        if (!cOUILockScreenPwdInputView3.mEnableInputCount || cOUILockScreenPwdInputView3.getInputCount() >= this.mInputView.getMinInputCount()) {
            changeNextTransparentImageResource(true);
        } else {
            changeNextTransparentImageResource(false);
        }
        setForceDarkAllowed(false);
    }

    public final void changeNextTransparentImageResource(boolean z) {
        if (this.mAllowNext == z) {
            return;
        }
        this.mAllowNext = z;
        if (z && this.mScenesMode == 1) {
            this.mNextIcon.setImageResource(R.drawable.coui_input_lock_screen_pwd_next_desktop_src_allow);
            return;
        }
        if (!z && this.mScenesMode == 1) {
            this.mNextIcon.setImageResource(R.drawable.coui_input_lock_screen_pwd_next_desktop_src);
            return;
        }
        ImageView imageView = this.mNextIcon;
        if (z) {
            imageView.setImageResource(R.drawable.coui_input_lock_screen_pwd_next_src_allow);
            this.mNextIcon.setBackgroundResource(R.drawable.coui_input_lock_screen_pwd_next_bg);
        } else {
            imageView.setBackgroundResource(R.drawable.coui_input_lock_screen_pwd_next_bg);
            this.mNextIcon.setImageResource(R.drawable.coui_input_lock_screen_pwd_next_src);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws NumberFormatException {
        super.dispatchDraw(canvas);
        if (this.mScenesMode == 1 && this.mNextIcon.getVisibility() == 0 && UIUtil.confirmLevelAnim(AnimLevel.MID_END)) {
            this.mNextIconPath.reset();
            Path path = this.mNextIconPath;
            float scaleY = (this.mNextIcon.getScaleY() * this.mNextIcon.getHeight()) / 2.0f;
            Path.Direction direction = Path.Direction.CCW;
            path.addCircle((this.mNextIcon.getRight() + this.mNextIcon.getLeft()) / 2.0f, (this.mNextIcon.getBottom() + this.mNextIcon.getTop()) / 2.0f, scaleY, direction);
            float right = (this.mNextIcon.getRight() + this.mNextIcon.getLeft()) / 2.0f;
            float bottom = (this.mNextIcon.getBottom() + this.mNextIcon.getTop()) / 2.0f;
            float scaleY2 = (this.mNextIcon.getScaleY() * this.mNextIcon.getMeasuredHeight()) / 2.0f;
            int iSave = canvas.save();
            Matrix matrix = this.mInnerShadowMatrix;
            if (matrix == null) {
                this.mInnerShadowMatrix = new Matrix();
            } else {
                matrix.reset();
            }
            this.mInnerShadowMatrix.postScale(this.mNextIcon.getScaleY(), this.mNextIcon.getScaleY());
            this.mInnerShadowMatrix.postTranslate(right - scaleY2, bottom - scaleY2);
            canvas.drawBitmap(this.mInnerShadowBitmap, this.mInnerShadowMatrix, null);
            canvas.clipPath(this.mNextIconPath);
            canvas.restoreToCount(iSave);
            Path path2 = this.mNextIconPath;
            int iSave2 = canvas.save();
            canvas.clipPath(path2);
            if (this.mBorderPaint == null) {
                Paint paint = new Paint(1);
                this.mBorderPaint = paint;
                paint.setColor(this.mBorderLineColor);
                this.mBorderPaint.setStyle(Paint.Style.STROKE);
                this.mBorderPaint.setStrokeWidth(this.mButtonBorderWidth * 2.0f);
            }
            canvas.drawPath(path2, this.mBorderPaint);
            canvas.restoreToCount(iSave2);
            if (this.mLightEffectAlpha > 0.0f) {
                if (this.mRefreshLightEffectPath) {
                    float right2 = (this.mNextIcon.getRight() + this.mNextIcon.getLeft()) / 2.0f;
                    float bottom2 = (this.mNextIcon.getBottom() + this.mNextIcon.getTop()) / 2.0f;
                    float f = this.mLightShaderRadius;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    this.mGradient = new RadialGradient(right2, bottom2, f, new int[]{0, this.mOuterGradientColor1, this.mOuterGradientColor2, this.mOuterGradientColor3, 0}, new float[]{0.0f, 0.3f, 0.6f, 0.8f, 1.0f}, tileMode);
                    RadialGradient radialGradient = new RadialGradient(right2, bottom2, this.mNextIconRadius, new int[]{0, this.mInnerGradientColor1, this.mInnerGradientColor2}, new float[]{0.0f, 0.7f, 1.0f}, tileMode);
                    LightEffectHelper lightEffectHelper = this.mLightEffectHelper;
                    float f2 = this.mNextIconRadius;
                    float f3 = this.mLightShaderRadius;
                    RadialGradient radialGradient2 = this.mGradient;
                    lightEffectHelper.mInnerLightRadius = f2;
                    lightEffectHelper.mOuterLightRadiusStart = 0.6f * f3;
                    lightEffectHelper.mOuterLightRadiusEnd = f3;
                    lightEffectHelper.mInnerLightShader = radialGradient;
                    lightEffectHelper.mOuterLightShader = radialGradient2;
                    this.mInputViewPath.reset();
                    this.mInputViewPath.addRoundRect(this.mInputView.getLeft(), this.mInputView.getTop(), this.mInputView.getRight(), this.mInputView.getBottom(), this.mInputView.getHeight() / 2.0f, this.mInputView.getHeight() / 2.0f, direction);
                    this.mLightEffectPath.reset();
                    this.mLightEffectPath.addCircle(right2, bottom2, this.mLightShaderRadius, direction);
                    this.mLightEffectPath.op(this.mInputViewPath, Path.Op.INTERSECT);
                    this.mRefreshLightEffectPath = false;
                }
                canvas.save();
                float right3 = (this.mNextIcon.getRight() + this.mNextIcon.getLeft()) / 2.0f;
                float bottom3 = (this.mNextIcon.getBottom() + this.mNextIcon.getTop()) / 2.0f;
                LightEffectHelper lightEffectHelper2 = this.mLightEffectHelper;
                float scaleX = this.mNextIcon.getScaleX();
                Path path3 = this.mLightEffectPath;
                Paint paint2 = this.mClipPaint;
                if (paint2 == null) {
                    lightEffectHelper2.getClass();
                } else if (lightEffectHelper2.mInnerLightShader != null && lightEffectHelper2.mOuterLightShader != null) {
                    float f4 = lightEffectHelper2.mOuterLightRadiusEnd;
                    float f5 = lightEffectHelper2.mOuterLightRadiusStart;
                    float f6 = (((lightEffectHelper2.mOuterLightAlpha / 255.0f) * (f4 - f5)) + f5) / f4;
                    lightEffectHelper2.mRadialMatrix.reset();
                    lightEffectHelper2.mRadialMatrix.setScale(f6, f6, right3, bottom3);
                    lightEffectHelper2.mOuterLightShader.setLocalMatrix(lightEffectHelper2.mRadialMatrix);
                    paint2.setShader(lightEffectHelper2.mOuterLightShader);
                    paint2.setAlpha((int) lightEffectHelper2.mOuterLightAlpha);
                    paint2.setBlendMode(BlendMode.LIGHTEN);
                    canvas.drawPath(path3, paint2);
                    lightEffectHelper2.mRadialMatrix.reset();
                    lightEffectHelper2.mRadialMatrix.setScale(scaleX, scaleX, right3, bottom3);
                    lightEffectHelper2.mInnerLightShader.setLocalMatrix(lightEffectHelper2.mRadialMatrix);
                    paint2.setShader(lightEffectHelper2.mInnerLightShader);
                    paint2.setAlpha((int) lightEffectHelper2.mInnerLightAlpha);
                    canvas.drawCircle(right3, bottom3, lightEffectHelper2.mInnerLightRadius * scaleX, paint2);
                }
                canvas.restore();
            }
        }
    }

    public final void executeLightEffectAnimator(boolean z) {
        if (this.mLightEffectHelper == null) {
            LightEffectHelper lightEffectHelper = new LightEffectHelper();
            lightEffectHelper.mTargetView = this;
            lightEffectHelper.mRadialMatrix = new Matrix();
            lightEffectHelper.mInnerLightRadius = 0.0f;
            lightEffectHelper.mOuterLightRadiusStart = 0.0f;
            lightEffectHelper.mOuterLightRadiusEnd = 0.0f;
            lightEffectHelper.mInnerLightShader = null;
            lightEffectHelper.mOuterLightShader = null;
            VarHandle.storeStoreFence();
            this.mLightEffectHelper = lightEffectHelper;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            lightEffectHelper.setCallback(anonymousClass2);
        }
        int i = 0;
        if (this.mButtonScaleHelper == null) {
            COUIPressFeedbackHelper cOUIPressFeedbackHelper = new COUIPressFeedbackHelper(this.mNextIcon, 0);
            this.mButtonScaleHelper = cOUIPressFeedbackHelper;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = this;
            VarHandle.storeStoreFence();
            cOUIPressFeedbackHelper.setCallback(anonymousClass3);
        }
        LightEffectHelper lightEffectHelper2 = this.mLightEffectHelper;
        if (lightEffectHelper2.mInnerLightAnimator == null) {
            COUISpringForce cOUISpringForceM = ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 0.3f);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder(lightEffectHelper2.mInnerLightAlpha));
            lightEffectHelper2.mInnerLightAnimator = cOUISpringAnimation;
            cOUISpringAnimation.setSpring(cOUISpringForceM);
            COUISpringAnimation cOUISpringAnimation2 = lightEffectHelper2.mInnerLightAnimator;
            LightEffectHelper$$ExternalSyntheticLambda0 lightEffectHelper$$ExternalSyntheticLambda0 = new LightEffectHelper$$ExternalSyntheticLambda0(i);
            lightEffectHelper$$ExternalSyntheticLambda0.f$0 = lightEffectHelper2;
            VarHandle.storeStoreFence();
            cOUISpringAnimation2.addUpdateListener(lightEffectHelper$$ExternalSyntheticLambda0);
        }
        if (lightEffectHelper2.mOuterLightAnimator == null) {
            COUISpringForce cOUISpringForceM2 = ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 0.3f);
            COUISpringAnimation cOUISpringAnimation3 = new COUISpringAnimation(new FloatValueHolder(lightEffectHelper2.mOuterLightAlpha));
            lightEffectHelper2.mOuterLightAnimator = cOUISpringAnimation3;
            cOUISpringAnimation3.setSpring(cOUISpringForceM2);
            COUISpringAnimation cOUISpringAnimation4 = lightEffectHelper2.mOuterLightAnimator;
            LightEffectHelper$$ExternalSyntheticLambda0 lightEffectHelper$$ExternalSyntheticLambda02 = new LightEffectHelper$$ExternalSyntheticLambda0(1);
            lightEffectHelper$$ExternalSyntheticLambda02.f$0 = lightEffectHelper2;
            VarHandle.storeStoreFence();
            cOUISpringAnimation4.addUpdateListener(lightEffectHelper$$ExternalSyntheticLambda02);
        }
        lightEffectHelper2.mInnerLightAnimator.animateToFinalPosition(z ? 255.0f : 0.0f);
        lightEffectHelper2.mOuterLightAnimator.getSpring().setResponse(z ? 0.3f : 0.6f);
        lightEffectHelper2.mOuterLightAnimator.animateToFinalPosition(z ? 255.0f : 0.0f);
        this.mButtonScaleHelper.executeFeedbackAnimator(z);
    }

    public COUILockScreenPwdInputView getInputView() {
        return this.mInputView;
    }

    public int getLayoutResId() {
        return R.layout.coui_input_lock_screen_pwd_layout;
    }

    public ImageView getNextIconView() {
        return this.mNextIcon;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0 && i2 > 0 && this.mScenesMode == 1 && this.mNextIcon.getVisibility() == 0 && UIUtil.confirmLevelAnim(AnimLevel.MID_END)) {
            this.mLightShaderRadius = (i - (this.mInputView.getMeasuredWidth() / 2.0f)) - (this.mNextIcon.getMeasuredWidth() / 2.0f);
            this.mNextIconRadius = this.mNextIcon.getMeasuredWidth() / 2.0f;
            this.mRefreshLightEffectPath = true;
            this.mNextIconPath.reset();
            float measuredHeight = this.mNextIcon.getMeasuredHeight() / 2.0f;
            this.mNextIconPath.addCircle(measuredHeight, measuredHeight, measuredHeight, Path.Direction.CCW);
            InnerShadowHelper innerShadowHelper = this.mInnerShadowHelper;
            if (innerShadowHelper == null) {
                this.mInnerShadowHelper = new InnerShadowHelper(this.mNextIcon.getMeasuredWidth(), this.mNextIcon.getMeasuredHeight());
            } else {
                List list = innerShadowHelper.mShadowLayerPaints;
                if (list != null) {
                    list.clear();
                }
                List list2 = innerShadowHelper.mShadowLayerPaths;
                if (list2 != null) {
                    list2.clear();
                }
            }
            this.mInnerShadowHelper.addInnerShadowLayer(32.0f, -8.0f, this.mUpperInnerShadowColor, 20.0f, this.mNextIconPath);
            this.mInnerShadowHelper.addInnerShadowLayer(8.0f, 2.0f, this.mLowerInnerShadowColor, 12.0f, this.mNextIconPath);
            this.mInnerShadowBitmap = this.mInnerShadowHelper.createInnerShadowBitmap();
        }
    }

    public void setCOUIEditTextChangeListener(COUIInputView.OnEditTextChangeListener onEditTextChangeListener) {
        this.mOnEditTextChangeListener = onEditTextChangeListener;
    }

    public boolean setCOUIInputMaxCount(int i) {
        if (i <= 0 || i < this.mInputView.getMinInputCount()) {
            return false;
        }
        this.mInputView.setMaxCount(i);
        return true;
    }

    public boolean setCOUIInputMinCount(int i) {
        if (i <= 0 || i > this.mInputView.getMaxCount()) {
            return false;
        }
        this.mInputView.setMinInputCount(i);
        COUILockScreenPwdInputView cOUILockScreenPwdInputView = this.mInputView;
        if (!cOUILockScreenPwdInputView.mEnableInputCount || cOUILockScreenPwdInputView.getMinInputCount() <= this.mInputView.getInputCount()) {
            changeNextTransparentImageResource(true);
        } else {
            changeNextTransparentImageResource(false);
        }
        return true;
    }

    public void setCOUIInputType(int i) {
        this.mInputView.setInputType(i);
    }

    public void setNextIcOnClickListener(NextIconCheckListener nextIconCheckListener) {
        this.mNextIconCheckListener = nextIconCheckListener;
    }

    public COUILockScreenPwdInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUILockScreenPwdInputLayout(Context context) {
        this(context, null);
    }
}
