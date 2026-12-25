package com.oplus.backup.sdk.common.plugin;

import android.os.Bundle;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.internal.LinkedTreeMap;
import com.oplus.backup.sdk.common.utils.BRLog;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BRPluginConfigParser {
    public static Bundle fromJson(JsonElement jsonElement) {
        Bundle bundle = new Bundle();
        if (!(jsonElement instanceof JsonObject)) {
            return null;
        }
        Iterator it = ((LinkedTreeMap.EntrySet) ((JsonObject) jsonElement).members.entrySet()).iterator();
        while (((LinkedTreeMap.KeySet.AnonymousClass1) it).hasNext()) {
            LinkedTreeMap.Node nodeNextNode = ((LinkedTreeMap.KeySet.AnonymousClass1) it).nextNode();
            String str = (String) nodeNextNode.getKey();
            JsonElement jsonElement2 = (JsonElement) nodeNextNode.getValue();
            jsonElement2.getClass();
            JsonArray jsonArray = jsonElement2 instanceof JsonArray ? (JsonArray) jsonElement2 : null;
            JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
            if (jsonArray == null || jsonArray.elements.size() > 0) {
                if (jsonArray != null) {
                    JsonElement jsonElement3 = (JsonElement) jsonArray.elements.get(0);
                    jsonElement3.getClass();
                    if (jsonElement3 instanceof JsonPrimitive) {
                        int size = jsonArray.elements.size();
                        String[] strArr = new String[size];
                        for (int i = 0; i < size; i++) {
                            JsonPrimitive jsonPrimitive2 = (JsonPrimitive) ((JsonElement) jsonArray.elements.get(i));
                            if (jsonPrimitive2.value instanceof String) {
                                strArr[i] = jsonPrimitive2.getAsString();
                            }
                        }
                        bundle.putStringArray(str, strArr);
                    }
                }
                if (jsonPrimitive != null) {
                    Object obj = jsonPrimitive.value;
                    if (obj instanceof Boolean) {
                        bundle.putBoolean(str, jsonPrimitive.getAsBoolean());
                    } else if (obj instanceof Number) {
                        bundle.putDouble(str, jsonPrimitive.getAsNumber().doubleValue());
                    } else if (obj instanceof String) {
                        bundle.putString(str, jsonPrimitive.getAsString());
                    } else {
                        BRLog.d("BRPluginConfigParser", "unable to transform json to bundle " + str);
                    }
                }
            } else {
                bundle.putStringArray(str, new String[0]);
            }
        }
        return bundle;
    }

    public static String getValue(String str, String str2) {
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf == -1) {
            return null;
        }
        int iIndexOf2 = str.indexOf("=", iIndexOf) + 1;
        int iIndexOf3 = str.indexOf(";", iIndexOf2);
        if (iIndexOf3 == -1) {
            iIndexOf3 = str.length();
        }
        return str.substring(iIndexOf2, iIndexOf3);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.oplus.backup.sdk.common.plugin.BRPluginConfig parse(java.io.InputStream r8) throws java.io.IOException {
        /*
            java.lang.String r0 = "close failed, "
            r1 = 0
            java.lang.String r2 = "BRPluginConfigParser"
            if (r8 != 0) goto L9
            r8 = r1
            goto L6d
        L9:
            java.io.InputStreamReader r3 = new java.io.InputStreamReader
            r3.<init>(r8)
            java.io.BufferedReader r4 = new java.io.BufferedReader
            r4.<init>(r3)
            java.lang.StringBuffer r3 = new java.lang.StringBuffer
            r3.<init>()
        L18:
            java.lang.String r5 = r4.readLine()     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25
            if (r5 == 0) goto L27
            r3.append(r5)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25
            goto L18
        L22:
            r1 = move-exception
            goto Ld7
        L25:
            r5 = move-exception
            goto L43
        L27:
            r8.close()     // Catch: java.lang.Exception -> L2e
            r4.close()     // Catch: java.lang.Exception -> L2e
            goto L69
        L2e:
            r8 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r0)
        L34:
            java.lang.String r8 = r8.getMessage()
            r4.append(r8)
            java.lang.String r8 = r4.toString()
            com.oplus.backup.sdk.common.utils.BRLog.w(r2, r8)
            goto L69
        L43:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L22
            r6.<init>()     // Catch: java.lang.Throwable -> L22
            java.lang.String r7 = "readInputStream, e ="
            r6.append(r7)     // Catch: java.lang.Throwable -> L22
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L22
            r6.append(r5)     // Catch: java.lang.Throwable -> L22
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Throwable -> L22
            com.oplus.backup.sdk.common.utils.BRLog.e(r2, r5)     // Catch: java.lang.Throwable -> L22
            r8.close()     // Catch: java.lang.Exception -> L62
            r4.close()     // Catch: java.lang.Exception -> L62
            goto L69
        L62:
            r8 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r0)
            goto L34
        L69:
            java.lang.String r8 = r3.toString()
        L6d:
            java.lang.String r0 = "encode"
            java.lang.String r0 = getValue(r8, r0)
            java.lang.String r3 = "version"
            java.lang.String r3 = getValue(r8, r3)
            java.lang.String r4 = "context"
            java.lang.String r8 = getValue(r8, r4)
            if (r8 == 0) goto L8a
            java.lang.String r4 = "\r|\n"
            java.lang.String r5 = ""
            java.lang.String r8 = r8.replaceAll(r4, r5)
        L8a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            java.lang.String r5 = ", "
            r4.append(r5)
            r4.append(r3)
            r4.append(r5)
            r4.append(r8)
            java.lang.String r3 = r4.toString()
            com.oplus.backup.sdk.common.utils.BRLog.d(r2, r3)
            java.lang.String r3 = "json"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld6
            com.google.gson.JsonElement r8 = com.google.gson.JsonParser.parseString(r8)     // Catch: java.lang.Exception -> Lb8
            android.os.Bundle r8 = fromJson(r8)     // Catch: java.lang.Exception -> Lb8
            goto Lcf
        Lb8:
            r8 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "parse failed: "
            r0.<init>(r3)
            java.lang.String r8 = r8.getMessage()
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            com.oplus.backup.sdk.common.utils.BRLog.w(r2, r8)
            r8 = r1
        Lcf:
            if (r8 == 0) goto Ld6
            com.oplus.backup.sdk.common.plugin.BRPluginConfig r1 = new com.oplus.backup.sdk.common.plugin.BRPluginConfig
            r1.<init>(r8)
        Ld6:
            return r1
        Ld7:
            r8.close()     // Catch: java.lang.Exception -> Lde
            r4.close()     // Catch: java.lang.Exception -> Lde
            goto Lf2
        Lde:
            r8 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r0)
            java.lang.String r8 = r8.getMessage()
            r3.append(r8)
            java.lang.String r8 = r3.toString()
            com.oplus.backup.sdk.common.utils.BRLog.w(r2, r8)
        Lf2:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.backup.sdk.common.plugin.BRPluginConfigParser.parse(java.io.InputStream):com.oplus.backup.sdk.common.plugin.BRPluginConfig");
    }
}
