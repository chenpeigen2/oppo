package androidx.media3.common.text;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import androidx.media3.common.text.Cue;
import com.google.common.base.Function;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CueGroup$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Integer.valueOf(((Cue) obj).zIndex);
            default:
                Bundle bundle = (Bundle) obj;
                Cue.Builder builder = new Cue.Builder();
                CharSequence charSequence = bundle.getCharSequence(Cue.FIELD_TEXT);
                if (charSequence != null) {
                    builder.setText(charSequence);
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(Cue.FIELD_CUSTOM_SPANS);
                    if (parcelableArrayList != null) {
                        SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                        int size = parcelableArrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = parcelableArrayList.get(i);
                            i++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i2 = bundle2.getInt(CustomSpanBundler.FIELD_START_INDEX);
                            int i3 = bundle2.getInt(CustomSpanBundler.FIELD_END_INDEX);
                            int i4 = bundle2.getInt(CustomSpanBundler.FIELD_FLAGS);
                            int i5 = bundle2.getInt(CustomSpanBundler.FIELD_TYPE, -1);
                            Bundle bundle3 = bundle2.getBundle(CustomSpanBundler.FIELD_PARAMS);
                            if (i5 == 1) {
                                bundle3.getClass();
                                bundle3.getString(RubySpan.FIELD_TEXT).getClass();
                                bundle3.getInt(RubySpan.FIELD_POSITION);
                                RubySpan rubySpan = new RubySpan();
                                VarHandle.storeStoreFence();
                                spannableStringValueOf.setSpan(rubySpan, i2, i3, i4);
                            } else if (i5 == 2) {
                                bundle3.getClass();
                                bundle3.getInt(TextEmphasisSpan.FIELD_MARK_SHAPE);
                                bundle3.getInt(TextEmphasisSpan.FIELD_MARK_FILL);
                                bundle3.getInt(TextEmphasisSpan.FIELD_POSITION);
                                TextEmphasisSpan textEmphasisSpan = new TextEmphasisSpan();
                                VarHandle.storeStoreFence();
                                spannableStringValueOf.setSpan(textEmphasisSpan, i2, i3, i4);
                            } else if (i5 == 3) {
                                spannableStringValueOf.setSpan(new HorizontalTextInVerticalContextSpan(), i2, i3, i4);
                            } else if (i5 == 4) {
                                bundle3.getClass();
                                bundle3.getString(VoiceSpan.FIELD_NAME).getClass();
                                VoiceSpan voiceSpan = new VoiceSpan();
                                VarHandle.storeStoreFence();
                                spannableStringValueOf.setSpan(voiceSpan, i2, i3, i4);
                            }
                        }
                        builder.setText(spannableStringValueOf);
                    }
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(Cue.FIELD_TEXT_ALIGNMENT);
                if (alignment != null) {
                    builder.setTextAlignment(alignment);
                }
                Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(Cue.FIELD_MULTI_ROW_ALIGNMENT);
                if (alignment2 != null) {
                    builder.setMultiRowAlignment(alignment2);
                }
                Bitmap bitmap = (Bitmap) bundle.getParcelable(Cue.FIELD_BITMAP_PARCELABLE);
                if (bitmap != null) {
                    builder.setBitmap(bitmap);
                } else {
                    byte[] byteArray = bundle.getByteArray(Cue.FIELD_BITMAP_BYTES);
                    if (byteArray != null) {
                        builder.setBitmap(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
                    }
                }
                String str = Cue.FIELD_LINE;
                if (bundle.containsKey(str)) {
                    String str2 = Cue.FIELD_LINE_TYPE;
                    if (bundle.containsKey(str2)) {
                        float f = bundle.getFloat(str);
                        int i6 = bundle.getInt(str2);
                        builder.line = f;
                        builder.lineType = i6;
                    }
                }
                String str3 = Cue.FIELD_LINE_ANCHOR;
                if (bundle.containsKey(str3)) {
                    builder.setLineAnchor(bundle.getInt(str3));
                }
                String str4 = Cue.FIELD_POSITION;
                if (bundle.containsKey(str4)) {
                    builder.setPosition(bundle.getFloat(str4));
                }
                String str5 = Cue.FIELD_POSITION_ANCHOR;
                if (bundle.containsKey(str5)) {
                    builder.setPositionAnchor(bundle.getInt(str5));
                }
                String str6 = Cue.FIELD_TEXT_SIZE;
                if (bundle.containsKey(str6)) {
                    String str7 = Cue.FIELD_TEXT_SIZE_TYPE;
                    if (bundle.containsKey(str7)) {
                        float f2 = bundle.getFloat(str6);
                        int i7 = bundle.getInt(str7);
                        builder.textSize = f2;
                        builder.textSizeType = i7;
                    }
                }
                String str8 = Cue.FIELD_SIZE;
                if (bundle.containsKey(str8)) {
                    builder.setSize(bundle.getFloat(str8));
                }
                String str9 = Cue.FIELD_BITMAP_HEIGHT;
                if (bundle.containsKey(str9)) {
                    builder.setBitmapHeight(bundle.getFloat(str9));
                }
                String str10 = Cue.FIELD_WINDOW_COLOR;
                if (bundle.containsKey(str10)) {
                    builder.setWindowColor(bundle.getInt(str10));
                }
                if (!bundle.getBoolean(Cue.FIELD_WINDOW_COLOR_SET, false)) {
                    builder.windowColorSet = false;
                }
                String str11 = Cue.FIELD_VERTICAL_TYPE;
                if (bundle.containsKey(str11)) {
                    builder.setVerticalType(bundle.getInt(str11));
                }
                String str12 = Cue.FIELD_SHEAR_DEGREES;
                if (bundle.containsKey(str12)) {
                    builder.setShearDegrees(bundle.getFloat(str12));
                }
                String str13 = Cue.FIELD_Z_INDEX;
                if (bundle.containsKey(str13)) {
                    builder.setZIndex(bundle.getInt(str13));
                }
                return builder.build();
        }
    }
}
