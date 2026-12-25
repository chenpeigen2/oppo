package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.util;

import android.text.TextUtils;
import com.github.promeg.pinyinhelper.Pinyin;
import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLItemComparator implements Comparator {
    public static final Companion Companion = new Companion();
    private static FpQLItemComparator sInstance;
    private Collator mCollator = Collator.getInstance(Locale.CHINA);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final FpQLItemComparator getDefault() {
            if (FpQLItemComparator.sInstance == null) {
                FpQLItemComparator.sInstance = new FpQLItemComparator();
            }
            return FpQLItemComparator.sInstance;
        }
    }

    public static int getLetterType(char c) {
        if (19968 <= c && c <= 40869) {
            return 2;
        }
        Companion.getClass();
        if ('0' <= c && c <= '9') {
            return 3;
        }
        if ('A' > c || c > 'Z') {
            return ('a' > c || c > 'z') ? 4 : 1;
        }
        return 1;
    }

    public static int getNumber(String str) {
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if ('0' > cCharAt || cCharAt >= ':') {
                break;
            }
            i++;
        }
        if (i > 8) {
            return -2;
        }
        if (i > 0) {
            return Integer.parseInt(str.substring(0, 1));
        }
        return Integer.MAX_VALUE;
    }

    @Override // java.util.Comparator
    public int compare(ItemSort itemSort, ItemSort itemSort2) {
        String strValueOf;
        String strValueOf2;
        char lowerCase;
        char lowerCase2;
        if (itemSort != null || itemSort2 != null) {
            if (itemSort == null) {
                return -1;
            }
            if (itemSort2 != null) {
                if (TextUtils.isEmpty(itemSort.getLabel())) {
                    strValueOf = itemSort.getPackageName();
                    strValueOf.getClass();
                } else {
                    strValueOf = String.valueOf(itemSort.getLabel());
                }
                if (TextUtils.isEmpty(itemSort2.getLabel())) {
                    strValueOf2 = itemSort2.getPackageName();
                    strValueOf2.getClass();
                } else {
                    strValueOf2 = String.valueOf(itemSort2.getLabel());
                }
                if (!TextUtils.equals(strValueOf, strValueOf2)) {
                    if (strValueOf.length() <= 0) {
                        return -1;
                    }
                    char cCharAt = strValueOf.charAt(0);
                    if (strValueOf2.length() > 0) {
                        char cCharAt2 = strValueOf2.charAt(0);
                        int letterType = getLetterType(cCharAt);
                        int letterType2 = getLetterType(cCharAt2);
                        if (letterType == 2) {
                            cCharAt = Pinyin.toPinyin(strValueOf).charAt(0);
                        }
                        if (letterType2 == 2) {
                            cCharAt2 = Pinyin.toPinyin(strValueOf2).charAt(0);
                        }
                        if (letterType == 2 && letterType2 == 2) {
                            Collator collator = this.mCollator;
                            collator.getClass();
                            return collator.compare(strValueOf, strValueOf2);
                        }
                        if (letterType == 1 && letterType2 == 2) {
                            char lowerCase3 = Character.toLowerCase(cCharAt);
                            char lowerCase4 = Character.toLowerCase(cCharAt2);
                            if (lowerCase4 == lowerCase3) {
                                return -1;
                            }
                            return lowerCase3 - lowerCase4;
                        }
                        if (letterType != 2 || letterType2 != 1) {
                            if (letterType != letterType2) {
                                return letterType - letterType2;
                            }
                            if (letterType == 1 && (lowerCase = Character.toLowerCase(cCharAt)) != (lowerCase2 = Character.toLowerCase(cCharAt2))) {
                                return lowerCase - lowerCase2;
                            }
                            return compare2(strValueOf, strValueOf2);
                        }
                        char lowerCase5 = Character.toLowerCase(cCharAt);
                        char lowerCase6 = Character.toLowerCase(cCharAt2);
                        if (lowerCase6 != lowerCase5) {
                            return lowerCase5 - lowerCase6;
                        }
                    }
                }
            }
            return 1;
        }
        return 0;
    }

    public final int compare2(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 0;
        }
        char[] charArray = str.toCharArray();
        char[] charArray2 = str2.toCharArray();
        int length = charArray.length;
        int length2 = charArray2.length;
        int i = length > length2 ? length2 : length;
        for (int i2 = 0; i2 < i; i2++) {
            char c = charArray[i2];
            char c2 = charArray2[i2];
            int letterType = getLetterType(c);
            int letterType2 = getLetterType(c2);
            if (letterType != letterType2) {
                return letterType - letterType2;
            }
            if (letterType == 1) {
                char lowerCase = Character.toLowerCase(c);
                char lowerCase2 = Character.toLowerCase(c2);
                if (lowerCase != lowerCase2) {
                    return lowerCase - lowerCase2;
                }
            } else if (letterType == 2) {
                if (c != c2) {
                    Collator collator = this.mCollator;
                    collator.getClass();
                    return collator.compare(str, str2);
                }
            } else if (letterType == 3) {
                int number = getNumber(str.substring(i2));
                int number2 = getNumber(str2.substring(i2));
                if (number != number2) {
                    if (number == -1) {
                        return 1;
                    }
                    if (number2 == -1) {
                        return -1;
                    }
                    return number - number2;
                }
            } else if (c != c2) {
                return c - c2;
            }
        }
        return length - length2;
    }
}
