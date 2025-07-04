package burp.utils;

import burp.BurpExtender;
import burp.IHttpRequestResponse;
import burp.IRequestInfo;
import burp.IResponseInfo;
import groovyjarjarpicocli.CommandLine;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URL;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: APIKit_v1.5.4.jar:burp/utils/CommonUtils.class */
public class CommonUtils {
    public static String combineURLs(String baseUrl, String relativeUrl) {
        if (baseUrl == null || baseUrl.trim().isEmpty() || baseUrl.equals("/")) {
            baseUrl = "/";
        } else if (!baseUrl.endsWith("/")) {
            baseUrl = baseUrl + "/";
        }
        if (baseUrl.equals("/")) {
            return "/" + relativeUrl;
        }
        String Protocol = CommandLine.Model.OptionSpec.DEFAULT_FALLBACK_VALUE;
        int protocolEndIndex = baseUrl.indexOf("://");
        if (protocolEndIndex != -1) {
            int protocolEndIndex2 = protocolEndIndex + 3;
            Protocol = baseUrl.substring(0, protocolEndIndex2);
            baseUrl = baseUrl.substring(protocolEndIndex2);
        }
        String relativeUrl2 = relativeUrl.replaceFirst("^/+", CommandLine.Model.OptionSpec.DEFAULT_FALLBACK_VALUE);
        String[] baseUrlParts = baseUrl.split("/");
        String lastSegment = baseUrlParts[baseUrlParts.length - 1];
        if (relativeUrl2.startsWith(lastSegment)) {
            relativeUrl2 = relativeUrl2.substring(lastSegment.length());
        }
        if (!relativeUrl2.startsWith("/")) {
            relativeUrl2 = "/" + relativeUrl2;
        }
        return Protocol + (baseUrl + relativeUrl2).replaceAll("/{2,}", "/");
    }

    public static String getUrlPath(URL url) {
        String path = url.getPath();
        while (true) {
            String path2 = path;
            if (path2.startsWith("/")) {
                path = path2.substring(1);
            } else {
                return path2;
            }
        }
    }

    public static String getUrlRootPath(URL url) {
        return url.getProtocol() + "://" + url.getHost() + ":" + url.getPort();
    }

    public static String GetLowestPath(URL url) {
        String path;
        String path2 = url.getPath();
        if (path2.length() == 0 || path2.endsWith("/")) {
            path = "/";
        } else {
            path = path2.substring(path2.lastIndexOf("/") + 1);
        }
        return path;
    }

    public static String getUrlWithoutFilename(URL url) {
        String urlRootPath = getUrlRootPath(url);
        String path = url.getPath();
        if (path.length() == 0) {
            path = "/";
        }
        if (url.getFile().endsWith("/?format=openapi")) {
            return urlRootPath + url.getFile();
        }
        if (path.endsWith("/")) {
            return urlRootPath + path;
        }
        return urlRootPath + path.substring(0, path.lastIndexOf("/") + 1);
    }

    public static Set<String> getUrlPathListWithCrossDir(URL url) {
        String urlRootPath = getUrlRootPath(url);
        String path = url.getPath();
        ArrayList<String> pathParts = new ArrayList<>(Arrays.asList(path.split("/")));
        if (!pathParts.isEmpty() && pathParts.get(0).isEmpty()) {
            pathParts.remove(0);
        }
        Set<String> UrlPathList = new LinkedHashSet<>();
        for (int i = 1; i < pathParts.size(); i++) {
            String partialPath = String.join("/", pathParts.subList(0, i));
            UrlPathList.add(urlRootPath + "/" + partialPath);
        }
        for (int i2 = pathParts.size() - 1; i2 > 0; i2--) {
            for (int j = 0; j < i2; j++) {
                String partialPath2 = String.join("/", pathParts.subList(0, i2));
                String backPath = String.join(CommandLine.Model.OptionSpec.DEFAULT_FALLBACK_VALUE, Collections.nCopies(j + 1, "/..;"));
                UrlPathList.add(urlRootPath + "/" + partialPath2 + backPath);
            }
        }
        UrlPathList.add(urlRootPath);
        return UrlPathList;
    }

    public static Set<String> getUrlPathList(URL url) {
        String urlRootPath = getUrlRootPath(url);
        String path = url.getPath();
        String tmppath = path;
        Set<String> UrlPathList = new HashSet<>();
        while (true) {
            if (tmppath.length() != 0 || tmppath.equals("/")) {
                tmppath = tmppath.substring(0, tmppath.lastIndexOf("/"));
                UrlPathList.add(urlRootPath + tmppath);
            } else {
                return UrlPathList;
            }
        }
    }

    public static String getCurrentDateTime() {
        Date d = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(d);
    }

    public static byte[] getHttpRequestBody(byte[] request) {
        IRequestInfo analyzeRequest = BurpExtender.getHelpers().analyzeRequest(request);
        int bodyOffset = analyzeRequest.getBodyOffset();
        return Arrays.copyOfRange(request, bodyOffset, request.length);
    }

    public static byte[] getHttpResponseBody(byte[] response) {
        IResponseInfo analyzeResponse = BurpExtender.getHelpers().analyzeResponse(response);
        int bodyOffset = analyzeResponse.getBodyOffset();
        return Arrays.copyOfRange(response, bodyOffset, response.length);
    }

    public static <E> E randomChoice(Collection<? extends E> collection) {
        int nextInt = new SecureRandom().nextInt(collection.size());
        collection.iterator();
        if (collection instanceof List) {
            return (E) ((List) collection).get(nextInt);
        }
        Iterator<? extends E> it = collection.iterator();
        for (int i = 0; i < nextInt; i++) {
            it.next();
        }
        return it.next();
    }

    public static String exceptionToString(Throwable throwable) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        throwable.printStackTrace(pw);
        return sw.toString();
    }

    public static Boolean isUnAuthResponse(IHttpRequestResponse httpRequestResponse) {
        int statusCode = BurpExtender.getHelpers().analyzeResponse(httpRequestResponse.getResponse()).getStatusCode();
        return Boolean.valueOf(statusCode == 200 || statusCode == 405 || statusCode == 500);
    }

    public static String getContentLength(IHttpRequestResponse httpRequestResponse) {
        byte[] response = httpRequestResponse.getResponse();
        String responseString = new String(response);
        String contentLength = "0";
        Pattern contentLengthPattern = Pattern.compile("Content-Length: (\\d+)");
        Matcher contentLengthMatcher = contentLengthPattern.matcher(responseString);
        if (contentLengthMatcher.find()) {
            contentLength = contentLengthMatcher.group(1);
        }
        return contentLength;
    }
}