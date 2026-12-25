package androidx.compose.foundation.internal;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.ui.graphics.AndroidColor_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DecodeHelper {
    private final Parcel parcel;

    public DecodeHelper(String str) {
        Parcel parcelObtain = Parcel.obtain();
        this.parcel = parcelObtain;
        byte[] bArrDecode = Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }

    public final FontWeight decodeFontWeight() {
        return new FontWeight(this.parcel.readInt());
    }

    public final SpanStyle decodeSpanStyle() {
        MutableSpanStyle mutableSpanStyle = new MutableSpanStyle();
        while (true) {
            if (this.parcel.dataAvail() > 1) {
                byte b = this.parcel.readByte();
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b != 4) {
                                if (b != 5) {
                                    if (b != 6) {
                                        if (b != 7) {
                                            if (b != 8) {
                                                if (b != 9) {
                                                    if (b != 10) {
                                                        if (b != 11) {
                                                            if (b == 12) {
                                                                if (this.parcel.dataAvail() < 20) {
                                                                    break;
                                                                }
                                                                mutableSpanStyle.setShadow(new Shadow(AndroidColor_androidKt.fromColorLong(Color.Companion, this.parcel.readLong()), (Float.floatToRawIntBits(this.parcel.readFloat()) << 32) | (Float.floatToRawIntBits(this.parcel.readFloat()) & 4294967295L), this.parcel.readFloat()));
                                                            } else {
                                                                continue;
                                                            }
                                                        } else {
                                                            if (this.parcel.dataAvail() < 4) {
                                                                break;
                                                            }
                                                            int i = this.parcel.readInt();
                                                            TextDecoration.Companion companion = TextDecoration.Companion;
                                                            boolean z = (companion.getLineThrough().getMask() & i) != 0;
                                                            boolean z2 = (i & companion.getUnderline().getMask()) != 0;
                                                            mutableSpanStyle.setTextDecoration((z && z2) ? companion.combine(CollectionsKt__CollectionsKt.listOf((Object[]) new TextDecoration[]{companion.getLineThrough(), companion.getUnderline()})) : z ? companion.getLineThrough() : z2 ? companion.getUnderline() : companion.getNone());
                                                        }
                                                    } else {
                                                        if (this.parcel.dataAvail() < 8) {
                                                            break;
                                                        }
                                                        mutableSpanStyle.m360setBackground8_81llA(AndroidColor_androidKt.fromColorLong(Color.Companion, this.parcel.readLong()));
                                                    }
                                                } else {
                                                    if (this.parcel.dataAvail() < 8) {
                                                        break;
                                                    }
                                                    mutableSpanStyle.setTextGeometricTransform(new TextGeometricTransform(this.parcel.readFloat(), this.parcel.readFloat()));
                                                }
                                            } else {
                                                if (this.parcel.dataAvail() < 4) {
                                                    break;
                                                }
                                                mutableSpanStyle.m361setBaselineShift_isdbwI(BaselineShift.m4389boximpl(this.parcel.readFloat()));
                                            }
                                        } else {
                                            if (this.parcel.dataAvail() < 5) {
                                                break;
                                            }
                                            mutableSpanStyle.m366setLetterSpacingR2X_6o(m351decodeTextUnitXSAIIZE());
                                        }
                                    } else {
                                        mutableSpanStyle.setFontFeatureSettings(this.parcel.readString());
                                    }
                                } else {
                                    if (this.parcel.dataAvail() < 1) {
                                        break;
                                    }
                                    byte b2 = this.parcel.readByte();
                                    mutableSpanStyle.m365setFontSynthesistDdu0R4(FontSynthesis.m4280boximpl(b2 == 0 ? FontSynthesis.Companion.m4283getNoneGVVA2EU() : b2 == 1 ? FontSynthesis.Companion.m4282getAllGVVA2EU() : b2 == 3 ? FontSynthesis.Companion.m4284getStyleGVVA2EU() : b2 == 2 ? FontSynthesis.Companion.m4285getWeightGVVA2EU() : FontSynthesis.Companion.m4283getNoneGVVA2EU()));
                                }
                            } else {
                                if (this.parcel.dataAvail() < 1) {
                                    break;
                                }
                                byte b3 = this.parcel.readByte();
                                int iM4278getItalic_LCdwA = (b3 != 0 && b3 == 1) ? FontStyle.Companion.m4278getItalic_LCdwA() : FontStyle.Companion.m4279getNormal_LCdwA();
                                mutableSpanStyle.m364setFontStylemLjRB2g(FontStyle.m4274boximpl(iM4278getItalic_LCdwA));
                            }
                        } else {
                            if (this.parcel.dataAvail() < 4) {
                                break;
                            }
                            mutableSpanStyle.setFontWeight(decodeFontWeight());
                        }
                    } else {
                        if (this.parcel.dataAvail() < 5) {
                            break;
                        }
                        mutableSpanStyle.m363setFontSizeR2X_6o(m351decodeTextUnitXSAIIZE());
                    }
                } else {
                    if (this.parcel.dataAvail() < 8) {
                        break;
                    }
                    mutableSpanStyle.m362setColor8_81llA(AndroidColor_androidKt.fromColorLong(Color.Companion, this.parcel.readLong()));
                }
            } else {
                break;
            }
        }
        return mutableSpanStyle.toSpanStyle();
    }

    /* renamed from: decodeTextUnit-XSAIIZE, reason: not valid java name */
    public final long m351decodeTextUnitXSAIIZE() {
        byte b = this.parcel.readByte();
        long jM4598getSpUIouoOA = b == 1 ? TextUnitType.Companion.m4598getSpUIouoOA() : b == 2 ? TextUnitType.Companion.m4597getEmUIouoOA() : TextUnitType.Companion.m4599getUnspecifiedUIouoOA();
        return TextUnitType.m4595equalsimpl0(jM4598getSpUIouoOA, TextUnitType.Companion.m4599getUnspecifiedUIouoOA()) ? TextUnit.Companion.m4589getUnspecifiedXSAIIZE() : TextUnitKt.pack(this.parcel.readFloat(), jM4598getSpUIouoOA);
    }
}
