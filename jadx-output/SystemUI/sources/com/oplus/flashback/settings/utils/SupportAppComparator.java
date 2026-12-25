package com.oplus.flashback.settings.utils;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.oplus.flashback.utils.LogUtils;
import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SupportAppComparator implements Comparator {
    public Collator mCollator;
    public PackageManager mPackageManager;

    static {
        Collator.getInstance(Locale.CHINA);
    }

    public static int getLetterType(char c) {
        if (c >= 19968 && c <= 40869) {
            return 3;
        }
        if (c >= '0' && c <= '9') {
            return 1;
        }
        if (c < 'A' || c > 'Z') {
            return (c < 'a' || c > 'z') ? 4 : 2;
        }
        return 2;
    }

    public static int getNumber(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length() && str.charAt(i2) >= '0' && str.charAt(i2) <= '9'; i2++) {
            i++;
        }
        if (i > 8) {
            return -3;
        }
        if (i > 0) {
            return Integer.parseInt(str.substring(0, i));
        }
        return Integer.MAX_VALUE;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) throws PackageManager.NameNotFoundException {
        String str = (String) obj2;
        try {
            PackageInfo packageInfo = this.mPackageManager.getPackageInfo((String) obj, 0);
            PackageInfo packageInfo2 = this.mPackageManager.getPackageInfo(str, 0);
            String string = packageInfo.applicationInfo.loadLabel(this.mPackageManager).toString();
            String string2 = packageInfo2.applicationInfo.loadLabel(this.mPackageManager).toString();
            if (string.isEmpty() || string2.isEmpty()) {
                return -1;
            }
            if (string.isEmpty() && string2.isEmpty()) {
                return 0;
            }
            char cCharAt = string.charAt(0);
            char cCharAt2 = string2.charAt(0);
            int letterType = getLetterType(cCharAt);
            int letterType2 = getLetterType(cCharAt2);
            if (letterType != letterType2) {
                return letterType - letterType2;
            }
            if (letterType != letterType2 || letterType != 2) {
                return compare2(string, string2);
            }
            char lowerCase = Character.toLowerCase(cCharAt);
            char lowerCase2 = Character.toLowerCase(cCharAt2);
            return (lowerCase != lowerCase2 || cCharAt == cCharAt2) ? lowerCase == lowerCase2 ? compare2(string, string2) : lowerCase - lowerCase2 : cCharAt2 - cCharAt;
        } catch (PackageManager.NameNotFoundException e) {
            LogUtils.e("SupportAppComparator", "sortSupportApps: NameNotFoundException->" + e.getMessage());
            return 0;
        }
    }

    public final int compare2(String str, String str2) {
        char[] charArray = str.toCharArray();
        char[] charArray2 = str2.toCharArray();
        int length = charArray.length;
        int length2 = charArray2.length;
        int iMin = Math.min(length, length2);
        for (int i = 0; i < iMin; i++) {
            char c = charArray[i];
            char c2 = charArray2[i];
            int letterType = getLetterType(c);
            int letterType2 = getLetterType(c2);
            if (letterType != letterType2) {
                return letterType - letterType2;
            }
            if (letterType == 3) {
                if (c != c2) {
                    return this.mCollator.compare(str, str2);
                }
            } else if (letterType == 1) {
                int number = getNumber(str.substring(i));
                int number2 = getNumber(str2.substring(i));
                if (number != number2) {
                    if (number == -1) {
                        return 1;
                    }
                    if (number2 == -1) {
                        return -1;
                    }
                    return number - number2;
                }
            } else if (letterType == 2) {
                char lowerCase = Character.toLowerCase(c);
                char lowerCase2 = Character.toLowerCase(c2);
                if (lowerCase == lowerCase2 && c != c2) {
                    return c2 - c;
                }
                if (lowerCase != lowerCase2) {
                    return lowerCase - lowerCase2;
                }
            } else if (c != c2) {
                return c - c2;
            }
        }
        return length - length2;
    }
}
