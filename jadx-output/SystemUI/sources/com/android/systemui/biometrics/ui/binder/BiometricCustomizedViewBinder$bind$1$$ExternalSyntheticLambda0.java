package com.android.systemui.biometrics.ui.binder;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.hardware.biometrics.PromptContentItem;
import android.hardware.biometrics.PromptContentItemBulletedText;
import android.hardware.biometrics.PromptContentItemPlainText;
import android.hardware.biometrics.PromptContentView;
import android.hardware.biometrics.PromptContentViewWithMoreOptionsButton;
import android.hardware.biometrics.PromptVerticalListContentView;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.BulletSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.biometrics.Utils;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BiometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LinearLayout f$0;
    public /* synthetic */ PromptContentView f$1;
    public /* synthetic */ View f$2;
    public /* synthetic */ Function0 f$3;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.widget.LinearLayout] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Resources.NotFoundException {
        ?? InflateContentView;
        ViewGroup viewGroup;
        PromptVerticalListContentView promptVerticalListContentView;
        String text;
        boolean z;
        boolean z2;
        int i;
        ?? r1 = this.f$0;
        PromptVerticalListContentView promptVerticalListContentView2 = this.f$1;
        View view = this.f$2;
        Function0 function0 = this.f$3;
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue == 0) {
            return Unit.INSTANCE;
        }
        Context context = view.getContext();
        if (promptVerticalListContentView2 instanceof PromptVerticalListContentView) {
            PromptVerticalListContentView promptVerticalListContentView3 = promptVerticalListContentView2;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            context.getResources();
            layoutInflaterFrom.getClass();
            InflateContentView = BiometricCustomizedViewBinderKt.inflateContentView(layoutInflaterFrom, R.layout.biometric_prompt_vertical_list_content_layout, promptVerticalListContentView3.getDescription());
            ArrayList arrayList = new ArrayList(promptVerticalListContentView3.getListItems());
            if (arrayList.isEmpty()) {
                promptVerticalListContentView = promptVerticalListContentView3;
                viewGroup = null;
            } else {
                int size = arrayList.size();
                viewGroup = null;
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    PromptContentItemPlainText promptContentItemPlainText = (PromptContentItem) obj2;
                    Resources resources = context.getResources();
                    boolean z3 = promptContentItemPlainText instanceof PromptContentItemPlainText;
                    if (z3) {
                        text = promptContentItemPlainText.getText();
                    } else {
                        if (!(promptContentItemPlainText instanceof PromptContentItemBulletedText)) {
                            Gson$$ExternalSyntheticBUOutline0.m$1(promptContentItemPlainText, "No such PromptContentItem: ");
                            return null;
                        }
                        text = ((PromptContentItemBulletedText) promptContentItemPlainText).getText();
                    }
                    if (!z3 && !(promptContentItemPlainText instanceof PromptContentItemBulletedText)) {
                        Gson$$ExternalSyntheticBUOutline0.m$1(promptContentItemPlainText, "No such PromptContentItem: ");
                        return null;
                    }
                    int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.biometric_prompt_content_padding_horizontal);
                    promptVerticalListContentView = promptVerticalListContentView3;
                    int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.biometric_prompt_content_space_width_between_items) / 2;
                    if (!z3) {
                        if (!(promptContentItemPlainText instanceof PromptContentItemBulletedText)) {
                            Gson$$ExternalSyntheticBUOutline0.m$1(promptContentItemPlainText, "No such PromptContentItem: ");
                            return null;
                        }
                        dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.biometric_prompt_content_list_item_bullet_gap_width) + (resources.getDimensionPixelSize(R.dimen.biometric_prompt_content_list_item_bullet_radius) * 2) + dimensionPixelSize2;
                    }
                    int i3 = (((iIntValue / 2) - dimensionPixelSize) - dimensionPixelSize2) - (dimensionPixelSize / 2);
                    TextPaint textPaint = new TextPaint();
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.TextAppearance_AuthCredential_ContentViewListItem, new int[]{android.R.attr.textSize});
                    int i4 = iIntValue;
                    textPaint.setTextSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
                    float fMeasureText = textPaint.measureText(text);
                    typedArrayObtainStyledAttributes.recycle();
                    if (((int) Math.ceil(fMeasureText / i3)) > resources.getInteger(R.integer.biometric_prompt_content_list_item_max_lines_if_two_column)) {
                        z = false;
                        break;
                    }
                    promptVerticalListContentView3 = promptVerticalListContentView;
                    iIntValue = i4;
                }
                promptVerticalListContentView = promptVerticalListContentView3;
            }
            z = true;
            if (z && arrayList.size() > 1 && arrayList.size() % 2 == 1) {
                arrayList.add(new PromptContentItemPlainText(""));
            }
            ViewGroup viewGroup2 = viewGroup;
            LinearLayout linearLayout = (LinearLayout) layoutInflaterFrom.inflate(R.layout.biometric_prompt_content_row_layout, viewGroup2);
            int size2 = arrayList.size();
            int i5 = 0;
            while (i5 < size2) {
                PromptContentItemPlainText promptContentItemPlainText2 = (PromptContentItem) arrayList.get(i5);
                Resources resources2 = context.getResources();
                TextView textView = (TextView) layoutInflaterFrom.inflate(R.layout.biometric_prompt_content_row_item_text_view, viewGroup2);
                int i6 = size2;
                ArrayList arrayList2 = arrayList;
                textView.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
                int maxEachItemCharacterNumber = PromptVerticalListContentView.getMaxEachItemCharacterNumber();
                if (promptContentItemPlainText2 instanceof PromptContentItemPlainText) {
                    textView.setText(Utils.ellipsize(promptContentItemPlainText2.getText(), maxEachItemCharacterNumber));
                    z2 = z;
                } else {
                    if (!(promptContentItemPlainText2 instanceof PromptContentItemBulletedText)) {
                        Gson$$ExternalSyntheticBUOutline0.m$1(promptContentItemPlainText2, "No such PromptContentItem: ");
                        return null;
                    }
                    PromptContentItemBulletedText promptContentItemBulletedText = (PromptContentItemBulletedText) promptContentItemPlainText2;
                    SpannableString spannableString = new SpannableString(Utils.ellipsize(promptContentItemBulletedText.getText(), maxEachItemCharacterNumber));
                    resources2.getClass();
                    z2 = z;
                    spannableString.setSpan(new BulletSpan(resources2.getDimensionPixelSize(R.dimen.biometric_prompt_content_list_item_bullet_gap_width), context.getColor(android.R.color.primary_text_holo_light), resources2.getDimensionPixelSize(R.dimen.biometric_prompt_content_list_item_bullet_radius)), 0, promptContentItemBulletedText.getText().length(), 33);
                    textView.setText(spannableString);
                }
                String description = promptVerticalListContentView.getDescription();
                if (description == null || description.length() == 0) {
                    i = 1;
                    if (InflateContentView.getChildCount() == 1) {
                        textView.setPadding(textView.getPaddingLeft(), 0, textView.getPaddingRight(), textView.getPaddingBottom());
                    }
                } else {
                    i = 1;
                }
                if (z2 && linearLayout.getChildCount() == i) {
                    linearLayout.addView(new Space(linearLayout.getContext()), new LinearLayout.LayoutParams(linearLayout.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_content_space_width_between_items), -1));
                }
                linearLayout.addView(textView);
                if (z2 && linearLayout.getChildCount() != 3) {
                    if (i5 != arrayList2.size() - 1) {
                        viewGroup2 = null;
                    }
                    i5++;
                    size2 = i6;
                    arrayList = arrayList2;
                    z = z2;
                }
                InflateContentView.addView(linearLayout);
                viewGroup2 = null;
                linearLayout = (LinearLayout) layoutInflaterFrom.inflate(R.layout.biometric_prompt_content_row_layout, (ViewGroup) null);
                i5++;
                size2 = i6;
                arrayList = arrayList2;
                z = z2;
            }
        } else {
            if (!(promptVerticalListContentView2 instanceof PromptContentViewWithMoreOptionsButton)) {
                Gson$$ExternalSyntheticBUOutline0.m$1(promptVerticalListContentView2, "No such PromptContentView: ");
                return null;
            }
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
            layoutInflaterFrom2.getClass();
            InflateContentView = BiometricCustomizedViewBinderKt.inflateContentView(layoutInflaterFrom2, R.layout.biometric_prompt_content_with_button_layout, ((PromptContentViewWithMoreOptionsButton) promptVerticalListContentView2).getDescription());
            Button button = (Button) InflateContentView.requireViewById(R.id.customized_view_more_options_button);
            BiometricCustomizedViewBinderKt$initLayout$1 biometricCustomizedViewBinderKt$initLayout$1 = new BiometricCustomizedViewBinderKt$initLayout$1();
            biometricCustomizedViewBinderKt$initLayout$1.$onMoreOptionsPressed = function0;
            VarHandle.storeStoreFence();
            button.setOnClickListener(biometricCustomizedViewBinderKt$initLayout$1);
            button.setText(context.getString(((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPromptIconViewBinder().getMoreStr()));
        }
        r1.addView(InflateContentView, new LinearLayout.LayoutParams(-1, -2));
        view.setVisibility(0);
        return Unit.INSTANCE;
    }
}
