package burp.application.apitypes.pathkit;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;

public class GroovyEvalTest {
    public static void main(String[] args) {
        String body = "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "<script>\n" +
                "    let base = \"\";\n" +
                "    let baseFull = \"\"+\"\";\n" +
                "    /**\n" +
                "     * 获取url参数\n" +
                "     */\n" +
                "    function getRequestUrl() {\n" +
                "        var url = location.search;\n" +
                "        var theRequest = new Object();\n" +
                "        if (url.indexOf(\"?\") != -1) {\n" +
                "            var str = url.substr(1);\n" +
                "            strs = str.split(\"&\");\n" +
                "            for(var i = 0; i < strs.length; i++) {\n" +
                "                theRequest[strs[i].split(\"=\")[0]]=decodeURI(strs[i].split(\"=\")[1]);\n" +
                "            }\n" +
                "        }\n" +
                "        return theRequest;\n" +
                "    }\n" +
                "\n" +
                "    let token = getRequestUrl().token;\n" +
                "    if (token == \"\" || token == null){\n" +
                "        token = window.localStorage.getItem('JmReport-Access-Token');\n" +
                "    }\n" +
                "    window.localStorage.setItem('JmReport-Access-Token',token);\n" +
                "</script>\n" +
                "<meta charset=\"utf-8\">\n" +
                "<meta name=\"viewport\" content=\"width=device-width\">\n" +
                "<title>在线设计</title>\n" +
                "<!-- vue -->\n" +
                "<script type=\"text/javascript\" src=\"/jmreport/desreport_/cdn/vue/vue.min.js\"></script>\n" +
                "<!-- iview -->\n" +
                "<link rel=\"stylesheet\" type=\"text/css\" href=\"/jmreport/desreport_/cdn/iview/iview.css\">\n" +
                "<script type=\"text/javascript\" src=\"/jmreport/desreport_/cdn/iview/iview.min.js\"></script>\n" +
                "<!-- axios -->\n" +
                "<script src=\"/jmreport/desreport_/cdn/axios/axios.min.js\"></script>\n" +
                "<script src=\"/jmreport/desreport_/cdn/axios/qs.min.js\"></script>\n" +
                "<!-- core -->\n" +
                "<script src=\"/jmreport/desreport_/js/core/request.js?v=v=1.0.7\"></script>\n" +
                "<script src=\"/jmreport/desreport_/js/core/api.js?v=v=1.0.7\"></script>\n" +
                "<!-- biz -->\n" +
                "<script src=\"/jmreport/desreport_/js/biz/manager.js?v=v=1.0.7\"></script>\n" +
                "\n" +
                "    <link rel=\"stylesheet\" href=\"/jmreport/desreport_/corelib/cust.css?v=v=1.0.7\">\n" +
                "    <link rel=\"shortcut icon\" href=\"/jmreport/desreport_/corelib/logo.png?v=v=1.0.7\" type=\"image/x-ico\">\n" +
                "</head>\n" +
                "<body style=\"background: #ffffff\">\n" +
                "<style>\n" +
                "\n" +
                "    .ivu-page,\n" +
                "    .ivu-page-prev,\n" +
                "    .ivu-page-next,\n" +
                "    .ivu-select-selection,\n" +
                "    .ivu-select-dropdown,\n" +
                "    .ivu-page.mini .ivu-page-options-elevator input\n" +
                "    {\n" +
                "        background-color: #ffffff;\n" +
                "        color: #515a6e;\n" +
                "    }\n" +
                "    .page{\n" +
                "        display: flex;\n" +
                "        justify-content: center;\n" +
                "        -webkit-box-pack: center;\n" +
                "    }\n" +
                "    .ivu-page-item{\n" +
                "        background-color: #ffffff;\n" +
                "        border: 1px solid rgba(131, 125, 125, 0.5);\n" +
                "    }\n" +
                "    .ivu-page-item-active{\n" +
                "        background-color: white;\n" +
                "        border: 1px solid #409eff;\n" +
                "    }\n" +
                "    .ivu-page-item a{\n" +
                "        margin: 0 6px;\n" +
                "        text-decoration: none;\n" +
                "        color: #515a6e;\n" +
                "    }\n" +
                "    .ivu-page-next a, .ivu-page-prev a {\n" +
                "        font-size: 14px;\n" +
                "        color: #515a6e;\n" +
                "    }\n" +
                "    .ivu-spin-fix{\n" +
                "        background-color: rgba(131, 125, 125, 0.5);\n" +
                "    }\n" +
                "</style>\n" +
                "<style>\n" +
                "    .title{\n" +
                "        font-size: 20px;\n" +
                "        color: #000000;\n" +
                "        text-align: center;\n" +
                "        line-height: 60px;\n" +
                "        font-weight: 500;\n" +
                "    }\n" +
                "    .ivu-layout-sider {\n" +
                "        transition: all .2s ease-in-out;\n" +
                "        position: relative;\n" +
                "        background: #ffffff;\n" +
                "    }\n" +
                "    .ivu-layout {\n" +
                "        display: flex;\n" +
                "        -webkit-box-orient: vertical;\n" +
                "        -webkit-box-direction: normal;\n" +
                "        flex-direction: column;\n" +
                "        -webkit-box-flex: 1;\n" +
                "        flex: auto;\n" +
                "        background: #ffffff;\n" +
                "    }\n" +
                "    .ivu-menu-dark.ivu-menu-vertical .ivu-menu-opened .ivu-menu-submenu-title  {\n" +
                "        background: #ffffff;\n" +
                "    }\n" +
                "    .ivu-menu-dark.ivu-menu-vertical .ivu-menu-opened {\n" +
                "        background: #ffffff;\n" +
                "    }\n" +
                "    .ivu-upload-list{\n" +
                "        display: none;\n" +
                "    }\n" +
                "    .ivu-table-tip table tbody tr td{\n" +
                "        background-color: ffffff;\n" +
                "        color: #000000;\n" +
                "    }\n" +
                "    .ivu-select-dropdown-list .ivu-select-item-focus{\n" +
                "        background: none !important;\n" +
                "    }\n" +
                "</style>\n" +
                "<!--引入自定义组件-->\n" +
                "<script type=\"text/x-template\" id=\"jurisdiction\">\n" +
                "  <div>\n" +
                "  <Modal\n" +
                "          :loading=\"loading\"\n" +
                "          v-model=\"shareModal\"\n" +
                "          :title=\"moduleTitle\"\n" +
                "          @on-cancel=\"handleShareCancel\"\n" +
                "          @on-ok=\"handleShareOk\"\n" +
                "          ok-text=\"创建连接\"\n" +
                "  >\n" +
                "    <i-form>\n" +
                "      <form-item label=\"过期时间:\">\n" +
                "        <RadioGroup v-model=\"jurisdictionData.termOfValidity\">\n" +
                "          <Radio v-for=\"item in termValidity\" :label=\"item.value\" :key=\"item.value\">\n" +
                "            <span>{{item.label}}</span>\n" +
                "          </Radio>\n" +
                "        </RadioGroup>\n" +
                "      </form-item> \n" +
                "      <form-item label=\"是否开启密码:\">\n" +
                "        <RadioGroup v-model=\"jurisdictionData.previewLockStatus\">\n" +
                "          <Radio v-for=\"item in lockOption\" :label=\"item.value\" :key=\"item.value\">\n" +
                "            <span>{{item.label}}</span>\n" +
                "          </Radio>\n" +
                "        </RadioGroup>\n" +
                "      </form-item>\n" +
                "    </i-form>\n" +
                "  </Modal>\n" +
                "  <Modal\n" +
                "          :loading=\"loading\"\n" +
                "          v-model=\"shareUrlModal\"\n" +
                "          title=\"分享链接\"\n" +
                "          @on-cancel=\"handleShareUrlCancel\"\n" +
                "  >\n" +
                "    <p slot=\"footer\">\n" +
                "      <Button type=\"primary\"  @click=\"handleShareUrlOk\">取消分享</Button>\n" +
                "    </p>\n" +
                "    <i-form>\n" +
                "      <form-item label=\"预览链接:\" style=\"display: flex\">\n" +
                "         <i-input v-model=\"jurisdictionData.previewUrl\" readonly style=\"width: 400px\"/>\n" +
                "      </form-item>\n" +
                "      <form-item label=\"预览密码\" style=\"display: flex\" v-if=\"jurisdictionData.previewLockStatus=='1'\">\n" +
                "        <i-input v-model=\"jurisdictionData.previewLock\" readonly  style=\"width: 100px\"/>\n" +
                "        <Button type=\"primary\" style=\"position: relative;left: 242px;\" @click=\"copyClick\">复制</Button>\n" +
                "      </form-item>\n" +
                "      <div v-else style=\"margin-top: 20px;height: 40px\">\n" +
                "          <Button type=\"primary\" style=\"float: right;margin-right: 16px\" @click=\"copyClick\">复制</Button>\n" +
                "      </div>\n" +
                "      </template>\n" +
                "    </i-form>\n" +
                "  </Modal>\n" +
                "  </div>\n" +
                "</script>\n" +
                "<script>\n" +
                "  Vue.component('j-jurisdiction', {\n" +
                "    template: '#jurisdiction',\n" +
                "    data() {\n" +
                "      return {\n" +
                "        id: \"\",\n" +
                "        loading: false,\n" +
                "        moduleTitle: \"创建分享链接\",\n" +
                "        shareModal: false,\n" +
                "        shareUrlModal:false,\n" +
                "        jurisdictionData: {\n" +
                "          \"id\": \"\",\n" +
                "          \"reportId\": \"\",\n" +
                "          \"previewUrl\": \"\",\n" +
                "          \"previewLock\": \"\",\n" +
                "          \"status\": \"\",\n" +
                "          \"termOfValidity\": \"1\",\n" +
                "          \"previewLockStatus\": \"0\"\n" +
                "        },\n" +
                "        termValidity: [\n" +
                "          {\n" +
                "            label: '永久有效',\n" +
                "            value: '1'\n" +
                "          },\n" +
                "          {\n" +
                "            label: '7天',\n" +
                "            value: '2'\n" +
                "          },\n" +
                "          {\n" +
                "            label: '1天',\n" +
                "            value: '3'\n" +
                "          }\n" +
                "        ],//过期时间\n" +
                "        lockOption: [\n" +
                "          {\n" +
                "            label: '否',\n" +
                "            value: '0'\n" +
                "          },\n" +
                "          {\n" +
                "            label: '是',\n" +
                "            value: '1'\n" +
                "          }\n" +
                "        ],//是否开启密码\n" +
                "      }\n" +
                "    },\n" +
                "    created() {\n" +
                "    },\n" +
                "    methods: {\n" +
                "      //创建分享连接关闭事件\n" +
                "      handleShareCancel() {\n" +
                "        this.shareModal = false\n" +
                "        this.close();\n" +
                "      },\n" +
                "      close(){\n" +
                "        this.jurisdictionData.id=\"\";\n" +
                "        this.jurisdictionData.reportId=\"\";\n" +
                "        this.jurisdictionData.previewUrl=\"\";\n" +
                "        this.jurisdictionData.previewLock=\"\";\n" +
                "        this.jurisdictionData.status=\"\";\n" +
                "        this.jurisdictionData.termOfValidity=\"1\";\n" +
                "        this.jurisdictionData.previewLockStatus=\"0\"\n" +
                "      },\n" +
                "      //创建分享连接确定事件\n" +
                "      handleShareOk() {\n" +
                "        this.jurisdictionData.status=\"0\"\n" +
                "        $http.post({\n" +
                "          contentType:'json',\n" +
                "          url: api.addAndEdit,\n" +
                "          data: this.jurisdictionData,\n" +
                "          success: (res) => {\n" +
                "            if (res) {\n" +
                "              let protocol = window.location.protocol;\n" +
                "              let host = window.location.host;\n" +
                "              //update-begin---author:wangshuai ---date:20220215  for：[issues/I4RQSO]配置了customPrePath值，但分享链接中没有/test\n" +
                "              let url = protocol+\"//\"+host+baseFull;\n" +
                "              //update-end---author:wangshuai ---date:20220215  for：[issues/I4RQSO]配置了customPrePath值，但分享链接中没有/test\n" +
                "              res.previewUrl = url+res.previewUrl;\n" +
                "              this.jurisdictionData = res\n" +
                "              this.shareModal = false\n" +
                "              this.shareUrlModal=true\n" +
                "            }\n" +
                "          },\n" +
                "          error:()=>{\n" +
                "            this.shareModal = true\n" +
                "            this.$Message.warning(\"创建连接失败！\")\n" +
                "          }\n" +
                "        })\n" +
                "      },\n" +
                "      //取消分享\n" +
                "      handleShareUrlOk(){\n" +
                "        let jurisdictionData={}\n" +
                "        jurisdictionData.id= this.jurisdictionData.id\n" +
                "        jurisdictionData.status= '1'\n" +
                "        jurisdictionData.reportId= this.jurisdictionData.reportId\n" +
                "        console.log(\"我进来了\")\n" +
                "        $http.post({\n" +
                "          contentType:'json',\n" +
                "          url: api.addAndEdit,\n" +
                "          data: jurisdictionData,\n" +
                "          success: (res) => {\n" +
                "            if (res) {\n" +
                "              this.$Message.success(\"取消分享成功！\")\n" +
                "              localStorage.removeItem(this.jurisdictionData.reportId);\n" +
                "              this.shareUrlModal=false\n" +
                "              this.close()\n" +
                "            }\n" +
                "          }\n" +
                "        }) \n" +
                "      },\n" +
                "      handleShareUrlCancel(){\n" +
                "        this.close()\n" +
                "      },\n" +
                "      //复制预览地址和密码\n" +
                "      copyClick(){\n" +
                "        let previewUrl = this.jurisdictionData.previewUrl;\n" +
                "        let previewLock = this.jurisdictionData.previewLock;\n" +
                "        let textarea = document.createElement('textarea');\n" +
                "        //update-begin---author:wangshuai ---date:20220315  for：[issues/I4WWKE]分享链接的预览密码能否忽略------------\n" +
                "        textarea.value = \"预览地址:  \"+previewUrl+\" \\n\"\n" +
                "        //兼容老数据，如果是否分享密码为空的话，也得需要加上预览密码\n" +
                "        //previewLockStatus 密码锁状态(0不存在密码锁，1存在密码锁)\n" +
                "        if(\"0\" != this.jurisdictionData.previewLockStatus){\n" +
                "          textarea.value =  textarea.value + \"预览密码:  \"+previewLock+\"\\n\"\n" +
                "        }\n" +
                "        textarea.value =  textarea.value + \"复制预览地址在浏览器打开\";\n" +
                "        //update-end---author:wangshuai ---date:20220315  for：[issues/I4WWKE]分享链接的预览密码能否忽略------------\n" +
                "        document.body.appendChild(textarea);\n" +
                "        textarea.select(); // 选择对象;\n" +
                "        document.execCommand(\"Copy\"); // 执行浏览器复制命令\n" +
                "        document.body.removeChild(textarea)\n" +
                "        this.$Message.success('复制成功');\n" +
                "      }\n" +
                "    }\n" +
                "  })\n" +
                "</script><div id=\"app\" style=\"padding-left: 30px\">\n" +
                "    <div class=\"layout\" style=\"margin-left: -30px;margin-top: -10px;\">\n" +
                "      <div style=\"background-color: #1890FF;height: 47px\">\n" +
                "        <span class=\"aui-logo\"></span>\n" +
                "        <span class=\"jimu-header\">欢迎进入积木报表工作台 </span>\n" +
                "      </div>\n" +
                "        <Layout>\n" +
                "            <Sider breakpoint=\"md\" collapsible :collapsed-width=\"78\" v-model=\"isCollapsed\">\n" +
                "                <i-menu theme=\"primary\" width=\"auto\" :class=\"menuitemClasses\" active-name=\"datainfo\" :open-names=\"['sub']\" @on-select=\"onMenuSelect\">\n" +
                "                    <Submenu name=\"sub\">\n" +
                "                        <template slot=\"title\">\n" +
                "                            <Icon type=\"ios-apps\"/></Icon>\n" +
                "                            报表管理\n" +
                "                        </template>\n" +
                "                        <Menu-Item name=\"datainfo\">\n" +
                "                            <Icon type=\"md-list\"/></Icon>\n" +
                "                            <span>数据报表</span>\n" +
                "                        </Menu-Item>\n" +
                "                        <Menu-Item name=\"chartinfo\">\n" +
                "                            <Icon type=\"md-images\"></Icon>\n" +
                "                            <span>图形报表</span>\n" +
                "                        </Menu-Item>\n" +
                "                        <Menu-Item name=\"printinfo\">\n" +
                "                            <Icon type=\"md-print\"></Icon>\n" +
                "                            <span>打印设计</span>\n" +
                "                        </Menu-Item>\n" +
                "                    </Submenu>\n" +
                "                </i-menu>\n" +
                "                <div slot=\"trigger\"></div>\n" +
                "            </Sider>\n" +
                "            <Tabs value=\"name1\" style=\"width: 100%\" @on-click=\"tabsClick\">\n" +
                "                <tab-pane icon=\"md-desktop\" label=\"报表设计\" name=\"name1\" class=\"jimu-tab\">\n" +
                "                  <div style=\"display: flex;justify-content:space-between;margin-left:16px;margin-right: 38px;\">\n" +
                "                    <div>\n" +
                "                      <i-input size=\"small\" v-model=\"name\" @keyup.enter.native=\"enterSearchClick\" placeholder=\"回车搜索报表名称\"></i-input>\n" +
                "                    </div>\n" +
                "                    <div class=\"page\">\n" +
                "                        <Page :total=\"page.total\"\n" +
                "                              show-total\n" +
                "                              show-elevator\n" +
                "                              :page-size=\"page.size\"\n" +
                "                              show-sizer\n" +
                "                              @on-change=\"handleCurrentChange\"\n" +
                "                              @on-page-size-change=\"handleSizeChange\"\n" +
                "                              size=\"small\">\n" +
                "                        </Page>\n" +
                "                    </div>\n" +
                "                    <div>\n" +
                "                      <i-select\n" +
                "                              transfer=\"true\"\n" +
                "                              v-model=\"previewModel\"\n" +
                "                              size=\"small\"\n" +
                "                              style=\"width: 78px;text-align: center;\">\n" +
                "                        <i-option  value=\"view\" style=\"font-size: 10px\">视图</i-option>\n" +
                "                        <i-option  value=\"list\" style=\"font-size: 10px\">列表</i-option>\n" +
                "                      </i-select>\n" +
                "                    </div>\n" +
                "                  </div>\n" +
                "                    <div style=\"display: flex;flex-wrap: wrap;\" v-if=\"previewModel =='view'\">\n" +
                "                        <div class=\"excel-view-item excel-list-add\">\n" +
                "                            <a @click=\"createExcel\">\n" +
                "                                <i class=\"ivu-icon ivu-icon-md-add\" style=\"font-size:20px; padding-bottom: 5px;\"></i>\n" +
                "                                <p style=\"letter-spacing: 2px;font-size: 14px;\">新建报表</p>\n" +
                "                            </a>\n" +
                "                        </div>\n" +
                "\n" +
                "                        <!-- 循环开始 &ndash;&gt;-->\n" +
                "                        <div\n" +
                "                                v-for=\"(item,index) in dataSource\"\n" +
                "                                :key=\"index\"\n" +
                "                                class=\"excel-view-item\"\n" +
                "                                @mouseover=\"item.editable=true\"\n" +
                "                                @mouseout=\"item.editable=false\">\n" +
                "\n" +
                "                            <!-- 缩略图 &ndash;&gt;-->\n" +
                "                            <div class=\"thumb\">\n" +
                "                                <img :src=\"getThumbSrc(item)\"/>\n" +
                "                                <div class=\"excel-edit-container\" v-show=\"item.editable\">\n" +
                "                                    <a :href=\"getExcelEditUrl(item)\" target=\"_blank\">\n" +
                "                                        设计\n" +
                "                                    </a>\n" +
                "                                </div>\n" +
                "                            </div>\n" +
                "\n" +
                "                            <!-- 底部 &ndash;&gt;-->\n" +
                "                            <div class=\"item-footer\">\n" +
                "                                <span class=\"item-name\">{{ item.name }}</span>\n" +
                "                                <div>\n" +
                "                                    <a class=\"opt-show\" :href=\"getExcelViewUrl(item)\" target=\"_blank\">\n" +
                "                                        <Tooltip content=\"预览模板\" placement=\"top\">\n" +
                "                                            <i class=\"ivu-icon ivu-icon-ios-eye-outline\" style=\"font-size: 16px\"></i>\n" +
                "                                        </Tooltip>\n" +
                "                                    </a>\n" +
                "                                    <a class=\"opt-show\" v-show=\"userMessage\" @click=\"setTemplate(item,1)\">\n" +
                "                                        <Tooltip content=\"收藏模板\" placement=\"top\">\n" +
                "                                            <i class=\"ivu-icon ivu-icon-ios-star-outline\" style=\"font-size: 16px\"></i>\n" +
                "                                        </Tooltip>\n" +
                "                                    </a>\n" +
                "                                    <a class=\"opt-show\" @click=\"handleDelete(item)\">\n" +
                "                                        <Tooltip content=\"删除模板\" placement=\"top\">\n" +
                "                                            <i class=\"ivu-icon ivu-icon-ios-trash\" style=\"font-size: 16px\"></i>\n" +
                "                                        </Tooltip>\n" +
                "                                    </a>\n" +
                "                                    <a class=\"opt-show\" @click=\"handleCopy(item)\">\n" +
                "                                        <Tooltip content=\"复制模板\" placement=\"top\">\n" +
                "                                            <i class=\"ivu-icon ivu-icon-ios-browsers\" style=\"font-size: 16px\"></i>\n" +
                "                                        </Tooltip>\n" +
                "                                    </a>\n" +
                "                                    <a class=\"opt-show\" @click=\"handleShare(item.id)\">\n" +
                "                                        <Tooltip content=\"分享\" placement=\"top\">\n" +
                "                                            <i class=\"ivu-icon ivu-icon-ios-share-alt\" style=\"font-size: 16px\"></i>\n" +
                "                                        </Tooltip>\n" +
                "                                    </a>\n" +
                "                                </div>\n" +
                "\n" +
                "                            </div>\n" +
                "                        </div>\n" +
                "                        <!-- 循环结束 &ndash;&gt;-->\n" +
                "                    </div>\n" +
                "                  <div v-else style=\"padding: 10px 10px\">\n" +
                "                    <i-button type=\"primary\" @click=\"createExcel\"  size=\"small\" style=\"margin-left: 6px;width:78px;font-size: 10px\">\n" +
                "                        新建报表\n" +
                "                    </i-button>\n" +
                "                    <i-table size=\"small\" style=\"margin-top: 10px\"  border :columns=\"listColumns\" :data=\"dataSource\">\n" +
                "                      <template slot-scope=\"{ row, index }\" slot=\"action\">\n" +
                "                        <a class=\"opt-list-show\" :href=\"getExcelViewUrl(row)\" target=\"_blank\">\n" +
                "                          <Tooltip transfer=\"true\" content=\"预览模板\" placement=\"top\">\n" +
                "                            <i class=\"ivu-icon ivu-icon-ios-eye-outline\" style=\"font-size: 16px\"></i>\n" +
                "                          </Tooltip>\n" +
                "                        </a>\n" +
                "                        <a class=\"opt-list-show\" :href=\"getExcelEditUrl(row)\" target=\"_blank\">\n" +
                "                          <Tooltip transfer=\"true\" content=\"编辑\" placement=\"top\">\n" +
                "                            <i class=\"ivu-icon ivu-icon-md-create\" style=\"font-size: 16px\"></i>\n" +
                "                          </Tooltip>\n" +
                "                        </a>\n" +
                "                        <a class=\"opt-list-show\" v-show=\"userMessage\" @click=\"setTemplate(row,1)\">\n" +
                "                          <Tooltip transfer=\"true\" content=\"收藏模板\" placement=\"top\">\n" +
                "                            <i class=\"ivu-icon ivu-icon-ios-star-outline\" style=\"font-size: 16px\"></i>\n" +
                "                          </Tooltip>\n" +
                "                        </a>\n" +
                "                        <a class=\"opt-list-show\" @click=\"handleDelete(row)\">\n" +
                "                          <Tooltip transfer=\"true\" content=\"删除模板\" placement=\"top\">\n" +
                "                            <i class=\"ivu-icon ivu-icon-ios-trash\" style=\"font-size: 16px\"></i>\n" +
                "                          </Tooltip>\n" +
                "                        </a>\n" +
                "                        <a class=\"opt-list-show\" @click=\"handleCopy(row)\">\n" +
                "                          <Tooltip transfer=\"true\" content=\"复制模板\" placement=\"top\">\n" +
                "                            <i class=\"ivu-icon ivu-icon-ios-browsers\" style=\"font-size: 16px\"></i>\n" +
                "                          </Tooltip>\n" +
                "                        </a>\n" +
                "                        <a class=\"opt-list-show\" @click=\"handleShare(row.id)\">\n" +
                "                          <Tooltip transfer=\"true\" content=\"分享\" placement=\"top\">\n" +
                "                            <i class=\"ivu-icon ivu-icon-ios-share-alt\" style=\"font-size: 16px\"></i>\n" +
                "                          </Tooltip>\n" +
                "                        </a>\n" +
                "                      </template>\n" +
                "                    </i-table>\n" +
                "                  </div>\n" +
                "                </tab-pane>\n" +
                "                <tab-pane icon=\"md-options\" label=\"模板案例\" name=\"name2\" class=\"jimu-tab\">\n" +
                "                  <div style=\"display: flex;justify-content:space-between;margin-left:16px;margin-right: 38px\">\n" +
                "                    <div>\n" +
                "                      <i-input size=\"small\" v-model=\"name\" @keyup.enter.native=\"loadData\" placeholder=\"回车搜索报表名称\"></i-input>\n" +
                "                    </div>\n" +
                "                    <div class=\"page\">\n" +
                "                        <Page :total=\"page.total\"\n" +
                "                              show-total\n" +
                "                              show-elevator\n" +
                "                              :page-size=\"page.size\"\n" +
                "                              show-sizer\n" +
                "                              @on-change=\"handleCurrentChange\"\n" +
                "                              @on-page-size-change=\"handleSizeChange\"\n" +
                "                              size=\"small\">\n" +
                "                        </Page>\n" +
                "                    </div>\n" +
                "                    <div>\n" +
                "                        <i-select\n" +
                "                                transfer=\"true\"\n" +
                "                                v-model=\"previewModel\"\n" +
                "                                size=\"small\"\n" +
                "                                style=\"width: 78px;text-align: center;\">\n" +
                "                          <i-option  value=\"view\" style=\"font-size: 10px\">视图</i-option>\n" +
                "                          <i-option  value=\"list\" style=\"font-size: 10px\">列表</i-option>\n" +
                "                        </i-select>\n" +
                "                      </div>\n" +
                "                    </div>\n" +
                "                    <div style=\"display: flex;flex-wrap: wrap;\" v-if=\"previewModel =='view'\">\n" +
                "\n" +
                "                        <!-- 循环开始 &ndash;&gt;-->\n" +
                "                        <div\n" +
                "                                v-for=\"(item,index) in dataSource\"\n" +
                "                                :key=\"index\"\n" +
                "                                class=\"excel-view-item\"\n" +
                "                                @mouseover=\"item.editable=true\"\n" +
                "                                @mouseout=\"item.editable=false\">\n" +
                "\n" +
                "                            <!-- 缩略图 &ndash;&gt;-->\n" +
                "                            <div class=\"thumb\">\n" +
                "                                <img :src=\"getThumbSrc(item)\"/>\n" +
                "                                <div class=\"excel-edit-container\" v-show=\"item.editable\">\n" +
                "                                    <a v-show=\"userMessage\" :href=\"getExcelEditUrl(item)\" target=\"_blank\">\n" +
                "                                        设计\n" +
                "                                    </a>\n" +
                "                                </div>\n" +
                "                            </div>\n" +
                "\n" +
                "                            <!-- 底部 &ndash;&gt;-->\n" +
                "                            <div class=\"item-footer\">\n" +
                "                                <span class=\"item-name\">{{ item.name }}</span>\n" +
                "                                <div style=\"margin-left: 14%;\">\n" +
                "                                    <a class=\"opt-show\" :href=\"getExcelViewUrl(item)\" target=\"_blank\">\n" +
                "                                        <Tooltip content=\"预览模板\" placement=\"top\">\n" +
                "                                            <i class=\"ivu-icon ivu-icon-ios-eye-outline\" style=\"font-size: 16px\"></i>\n" +
                "                                        </Tooltip>\n" +
                "                                    </a>\n" +
                "                                    <a class=\"opt-show\" v-show=\"userMessage\" @click=\"setTemplate(item,0)\">\n" +
                "                                        <Tooltip content=\"取消收藏\" placement=\"top\">\n" +
                "                                            <i class=\"ivu-icon ivu-icon-ios-star\" style=\"font-size: 16px\"></i>\n" +
                "                                        </Tooltip>\n" +
                "                                    </a>\n" +
                "                                    <a class=\"opt-show\" @click=\"handleCopy(item)\">\n" +
                "                                        <Tooltip content=\"复制模板\" placement=\"top\">\n" +
                "                                            <i class=\"ivu-icon ivu-icon-ios-browsers\" style=\"font-size: 16px\"></i>\n" +
                "                                        </Tooltip>\n" +
                "                                    </a>\n" +
                "                                </div>\n" +
                "                                <div v-show=\"userMessage\" >\n" +
                "                                    <Upload\n" +
                "                                            :headers=\"uploadHeader\"\n" +
                "                                            :before-upload=\"handleUpload\"\n" +
                "                                            :data=\"{'id':item.id}\"\n" +
                "                                            :action=\"actionUrl\"\n" +
                "                                            :format=\"['jpg','jpeg','png']\"\n" +
                "                                            :on-format-error=\"handleFormatError\"\n" +
                "                                            :on-exceeded-size=\"handleMaxSize\"\n" +
                "                                            :on-success=\"handleSuccess\">\n" +
                "                                        <Tooltip content=\"上传封面\" placement=\"top-end\">\n" +
                "                                            <i class=\"ivu-icon ivu-icon-md-image\" style=\"font-size: 16px\"></i>\n" +
                "                                        </Tooltip>\n" +
                "                                    </Upload>\n" +
                "                                </div>\n" +
                "                            </div>\n" +
                "                        </div>\n" +
                "                        <!-- 循环结束 &ndash;&gt;-->\n" +
                "                    </div>\n" +
                "                  <div v-else style=\"padding: 10px 10px\">\n" +
                "                    <i-button type=\"primary\" @click=\"createExcel\" style=\"margin-left: 6px;width:78px;font-size: 10px\" size=\"small\">\n" +
                "                      新建报表\n" +
                "                    </i-button>\n" +
                "                    <i-table size=\"small\" style=\"margin-top: 10px\"  border :columns=\"listColumns\" :data=\"dataSource\">\n" +
                "                      <template slot-scope=\"{ row, index }\" slot=\"action\">\n" +
                "                        <a class=\"opt-list-show\" :href=\"getExcelEditUrl(row)\" target=\"_blank\">\n" +
                "                          <Tooltip transfer=\"true\" content=\"编辑\" placement=\"top\">\n" +
                "                            <i class=\"ivu-icon ivu-icon-md-create\" style=\"font-size: 16px\"></i>\n" +
                "                          </Tooltip>\n" +
                "                        </a>\n" +
                "                        <a class=\"opt-list-show\" :href=\"getExcelViewUrl(row)\" target=\"_blank\">\n" +
                "                          <Tooltip transfer=\"true\" content=\"预览模板\" placement=\"top\">\n" +
                "                            <i class=\"ivu-icon ivu-icon-ios-eye-outline\" style=\"font-size: 16px\"></i>\n" +
                "                          </Tooltip>\n" +
                "                        </a>\n" +
                "                        <a class=\"opt-list-show\" v-show=\"userMessage\" @click=\"setTemplate(row,0)\">\n" +
                "                          <Tooltip transfer=\"true\" content=\"取消收藏\" placement=\"top\">\n" +
                "                            <i class=\"ivu-icon ivu-icon-ios-star\" style=\"font-size: 16px\"></i>\n" +
                "                          </Tooltip>\n" +
                "                        </a>\n" +
                "                        <a class=\"opt-list-show\" @click=\"handleCopy(row)\">\n" +
                "                          <Tooltip transfer=\"true\" content=\"复制模板\" placement=\"top\">\n" +
                "                            <i class=\"ivu-icon ivu-icon-ios-browsers\" style=\"font-size: 16px\"></i>\n" +
                "                          </Tooltip>\n" +
                "                        </a>\n" +
                "                      </template>\n" +
                "                    </i-table>\n" +
                "                  </div>\n" +
                "                </tab-pane>\n" +
                "            </Tabs>\n" +
                "        </Layout>\n" +
                "    </div>\n" +
                "    <j-jurisdiction ref=\"jurisdiction\"></j-jurisdiction>\n" +
                "</div>\n" +
                "<script>\n" +
                "    var BASE_URL=\"\"+\"\";\n" +
                "    var currentPage = new Vue({\n" +
                "        el: '#app',\n" +
                "        data: {\n" +
                "            isCollapsed: false,\n" +
                "            token:'',//token\n" +
                "            name:'',\n" +
                "            designerObj:{},\n" +
                "            loading:true,\n" +
                "            showEdit:false,\n" +
                "            dataSource:[],\n" +
                "            modalTitle:\"\",\n" +
                "            page: { //分页参数\n" +
                "                page: 1,\n" +
                "                size: 10,\n" +
                "                total: 0,\n" +
                "            },\n" +
                "            changecode : \"\",\n" +
                "            changename : \"\",\n" +
                "            menuitem : \"datainfo\",\n" +
                "            tabpan : \"name1\",\n" +
                "            userMessage: false,\n" +
                "            file:null,\n" +
                "            uploadHeader:{},\n" +
                "            actionUrl:\"\",\n" +
                "            previewModel:\"view\",//浏览方式\n" +
                "            listColumns: [\n" +
                "            {\n" +
                "              title: '报表名称',\n" +
                "              key: 'name',\n" +
                "              align: 'left',\n" +
                "              className: 'table-background'\n" +
                "            },\n" +
                "            {\n" +
                "              title: '操作',\n" +
                "              width: 240,\n" +
                "              align: 'center',\n" +
                "              slot: 'action',\n" +
                "              className: 'table-background',\n" +
                "              fixed:'right'\n" +
                "            }  \n" +
                "          ],//列表的列\n" +
                "        },\n" +
                "        computed: {\n" +
                "            menuitemClasses: function () {\n" +
                "                return [\n" +
                "                    'menu-item',\n" +
                "                    this.isCollapsed ? 'collapsed-menu' : ''\n" +
                "                ]\n" +
                "            }\n" +
                "        },\n" +
                "        mounted:function(){\n" +
                "           this.token = token;\n" +
                "            console.log(\"list_mount--------------\",this.token);\n" +
                "           this.uploadHeader = {\"X-Access-Token\":this.token};\n" +
                "           this.actionUrl=BASE_URL+\"/jmreport/putFile\";\n" +
                "           this.$nextTick(()=>{\n" +
                "                this.dataSource=[];\n" +
                "                this.userInfo();\n" +
                "            });\n" +
                "        },\n" +
                "        methods: {\n" +
                "            handleSizeChange(val){\n" +
                "                this.page.size = val;\n" +
                "                this.loadData();\n" +
                "            },\n" +
                "            handleCurrentChange (val) {\n" +
                "                this.page.page = val;\n" +
                "                this.loadData();\n" +
                "            },\n" +
                "            show: function () {\n" +
                "            },\n" +
                "            //查询用户信息并加载数据\n" +
                "            userInfo: function(){\n" +
                "                var that = this;\n" +
                "                $http.get({\n" +
                "                    url:api.userInfo,\n" +
                "                    data:{\n" +
                "                        token:that.token\n" +
                "                    },\n" +
                "                    success:(result)=>{\n" +
                "                        if (result.message != null && result.message != \"\"){\n" +
                "                            if (result.message === \"admin\"){\n" +
                "                                that.userMessage = true;\n" +
                "                            }\n" +
                "                        }\n" +
                "                        that.$nextTick(()=>{\n" +
                "                            that.loadData();\n" +
                "                        });\n" +
                "                    },\n" +
                "                    error:(err)=>{\n" +
                "                        that.handleSpinHide();\n" +
                "                    }\n" +
                "                },that)\n" +
                "            },\n" +
                "            //加载数据\n" +
                "            loadData: function(name){\n" +
                "                var that = this;\n" +
                "                if (name != null && name != \"\"){\n" +
                "                    that.tabpan = name;\n" +
                "                    that.page={page: 1,size: 10,total: 0,};\n" +
                "                }\n" +
                "                var url = \"\";\n" +
                "                that.dataSource=[];\n" +
                "                if (that.tabpan == \"name1\"){\n" +
                "                    url = api.excelQuery\n" +
                "                }else {\n" +
                "                    url = api.excelQueryByTemplate\n" +
                "                }\n" +
                "                $http.get({\n" +
                "                    url:url,\n" +
                "                    data:{\n" +
                "                        pageNo:that.page.page,\n" +
                "                        pageSize:that.page.size,\n" +
                "                        reportType:that.menuitem,\n" +
                "                        name:that.name,\n" +
                "                        token:that.token\n" +
                "                    },\n" +
                "                    success:(result)=>{\n" +
                "                        var ls = result.records;\n" +
                "                        that.page.total = result.total\n" +
                "                        if(ls && ls.length>0){\n" +
                "                            for(var i = 0;i<ls.length;i++){\n" +
                "                                //预览时设置报表打印宽度\n" +
                "                                let jsonStr = ls[i].jsonStr;\n" +
                "                                let width;\n" +
                "                                if(jsonStr){\n" +
                "                                    jsonStr = JSON.parse(jsonStr);\n" +
                "                                    width = jsonStr.printElWidth || jsonStr.dataRectWidth || 800;\n" +
                "                                    ls[i].printWidth = width;\n" +
                "                                }\n" +
                "                                ls[i].editable=false;\n" +
                "                            }\n" +
                "                            that.$nextTick(()=>{\n" +
                "                                that.dataSource =JSON.parse(JSON.stringify(ls));\n" +
                "                            });\n" +
                "                        }\n" +
                "                    },\n" +
                "                    error:(err)=>{\n" +
                "                        that.handleSpinHide();\n" +
                "                    }\n" +
                "                },that)\n" +
                "            },\n" +
                "            //新建报表\n" +
                "            createExcel: function(){\n" +
                "                var that = this;\n" +
                "                $http.post({\n" +
                "                    url:api.saveReport,\n" +
                "                    data:{},\n" +
                "                    contentType:'json',\n" +
                "                    success:(result)=>{\n" +
                "                        //update-begin---author:wangshuai ---date:20220215  for：[issues/I4SOSH]做完的积木报表，预览生成的访问地址，默认都加了token=null------------\n" +
                "                        let url = api.index+result.id+\"?menuType=\"+this.menuitem;\n" +
                "                        window.open(this.splicingToken(url));\n" +
                "                        //update-end---author:wangshuai ---date:20220215  for：[issues/I4SOSH]做完的积木报表，预览生成的访问地址，默认都加了token=null------------\n" +
                "                    }\n" +
                "                },that)\n" +
                "            },\n" +
                "            //未使用\n" +
                "            handleEditConfig: function(item){\n" +
                "                window.location.href = api.index+item.id+\"?token=\"+this.token;\n" +
                "            },\n" +
                "            /**\n" +
                "             * 为路径拼接token\n" +
                "             * @param url 需要拼接的路径\n" +
                "             * @return 拼接后的token \n" +
                "             */\n" +
                "            splicingToken(url){\n" +
                "              if(this.token && \"null\" != this.token){\n" +
                "                if(url.indexOf(\"?\")!=-1){\n" +
                "                  url =url + \"&token=\"+this.token;\n" +
                "                }else{\n" +
                "                  url =url + \"?token=\"+this.token;\n" +
                "                }\n" +
                "              }\n" +
                "              return url;\n" +
                "            },\n" +
                "            //删除报表\n" +
                "            handleDelete:function(item){\n" +
                "                $http.confirm({\n" +
                "                    title:'删除报表',\n" +
                "                    content:'是否确认删除?',\n" +
                "                    url:api.deleteReport,\n" +
                "                    data:{\n" +
                "                        id:item.id,\n" +
                "                        token:this.token\n" +
                "                    },\n" +
                "                    success:(result)=>{\n" +
                "                        this.loadData();\n" +
                "                    }\n" +
                "                },this);\n" +
                "            },\n" +
                "            //复制模版\n" +
                "            handleCopy: function(item){\n" +
                "                $http.confirm({\n" +
                "                    title:'复制报表',\n" +
                "                    content:'是否确认复制?',\n" +
                "                    url:api.reportCopy,\n" +
                "                    method:'get',\n" +
                "                    data:{\n" +
                "                        id:item.id,\n" +
                "                        token:this.token\n" +
                "                    },\n" +
                "                    success:(result)=>{\n" +
                "                        this.loadData();\n" +
                "                    }\n" +
                "                },this);\n" +
                "            },\n" +
                "            handlerViewExcel: function(item){\n" +
                "                console.log(item)\n" +
                "            },\n" +
                "            getExcelEditUrl: function(item){\n" +
                "                //update-begin---author:wangshuai ---date:20220215  for：[issues/I4SOSH]做完的积木报表，预览生成的访问地址，默认都加了token=null------------\n" +
                "                return this.splicingToken(api.index+item.id);\n" +
                "                //update-end---author:wangshuai ---date:20220215  for：[issues/I4SOSH]做完的积木报表，预览生成的访问地址，默认都加了token=null------------\n" +
                "            },\n" +
                "            getExcelViewUrl: function(item){\n" +
                "                //update-begin---author:wangshuai ---date:20220215  for：[issues/I4SOSH]做完的积木报表，预览生成的访问地址，默认都加了token=null------------\n" +
                "                return this.splicingToken(api.view+item.id);\n" +
                "                //update-end---author:wangshuai ---date:20220215  for：[issues/I4SOSH]做完的积木报表，预览生成的访问地址，默认都加了token=null------------\n" +
                "            },\n" +
                "            getLabelText1:function (createElement) {\n" +
                "                return createElement('div',\n" +
                "                    {\n" +
                "                        style:{color:'#fff'}\n" +
                "                    },\n" +
                "                    [\n" +
                "                        createElement('Icon',{props:{type:'ios-checkmark'}}),\n" +
                "                        '模板库'\n" +
                "                    ]\n" +
                "                )\n" +
                "            },\n" +
                "            onMenuSelect:function(name){\n" +
                "                this.menuitem = name;\n" +
                "                this.page={page: 1,size: 10,total: 0,};\n" +
                "                this.dataSource=[];\n" +
                "                this.name=\"\"\n" +
                "                this.loadData();\n" +
                "            },\n" +
                "            //报表设计和模板案例点击事件\n" +
                "            tabsClick(name){\n" +
                "               this.name=\"\"\n" +
                "               this.loadData(name) \n" +
                "            },\n" +
                "            //回车搜索事件\n" +
                "            enterSearchClick(){\n" +
                "                this.loadData()\n" +
                "            },\n" +
                "            //设置取消模版\n" +
                "            setTemplate: function(item,arg){\n" +
                "                var content = (arg == 1)?'是否确认设置为模板?':'是否确认取消模板?';\n" +
                "                let title = (arg == 1)?'收藏报表':'取消收藏报表'\n" +
                "                $http.confirm({\n" +
                "                    title:title,\n" +
                "                    content:content,\n" +
                "                    url:api.setTemplate,\n" +
                "                    method:'get',\n" +
                "                    data:{\n" +
                "                        id:item.id,\n" +
                "                        template:arg,\n" +
                "                        token:this.token\n" +
                "                    },\n" +
                "                    success:(result)=>{\n" +
                "                        this.loadData();\n" +
                "                    }\n" +
                "                },this);\n" +
                "            },\n" +
                "            handleUpload (file) {\n" +
                "                this.file = file;\n" +
                "                return true;\n" +
                "            },\n" +
                "            handleFormatError (file) {\n" +
                "                this.$Notice.warning({\n" +
                "                    title: '文件格式不正确',\n" +
                "                    desc: '文件 ' + file.name + ' 格式不正确，请上传 jpg 或 png 格式的图片。'\n" +
                "                });\n" +
                "            },\n" +
                "            handleMaxSize (file) {\n" +
                "                this.$Notice.warning({\n" +
                "                    title: '超出文件大小限制',\n" +
                "                    desc: '文件 ' + file.name + ' 太大，不能超过 2M。'\n" +
                "                });\n" +
                "            },\n" +
                "            handleSuccess (res) {\n" +
                "                if (res != null){\n" +
                "                    this.$Message.success(res.message);\n" +
                "                    this.dataSource.forEach((item,index,array)=>{\n" +
                "                        if (item.id === res.result.id){\n" +
                "                            item.thumb = res.result.thumb;\n" +
                "                        }\n" +
                "                    })\n" +
                "                }\n" +
                "            },\n" +
                "            handleSpinHide(){\n" +
                "               /* setTimeout(() => {\n" +
                "                    this.$Spin.hide();\n" +
                "                }, 3000);*/\n" +
                "            },\n" +
                "            //分享按钮点击事件\n" +
                "            handleShare(id){\n" +
                "                $http.get({\n" +
                "                    url:api.queryJurisdiction,\n" +
                "                    data:{reportId:id},\n" +
                "                    success:(result)=>{\n" +
                "                      if(result){\n" +
                "                          if(result.status=='0'){\n" +
                "                              let protocol = window.location.protocol;\n" +
                "                              let host = window.location.host;\n" +
                "                              let url = protocol+\"//\"+host+base;\n" +
                "                              result.previewUrl = url+result.previewUrl;\n" +
                "                              this.$refs.jurisdiction.jurisdictionData = result;\n" +
                "                              this.$refs.jurisdiction.shareUrlModal = true\n" +
                "                          }else{\n" +
                "                              //update-begin---author:wangshuai ---date:20220315  for：[issues/I4WWKE]分享链接的预览密码能否忽略------------\n" +
                "                              //兼容老数据没有是否显示密码的情况下;\n" +
                "                              //previewLockStatus 密码锁状态(0不存在密码锁，1存在密码锁);原来取消分享后的默认应该是1\n" +
                "                              if(!result.previewLockStatus){\n" +
                "                                result.previewLockStatus = \"1\"\n" +
                "                              }\n" +
                "                              //update-end---author:wangshuai ---date:20220315  for：[issues/I4WWKE]分享链接的预览密码能否忽略------------\n" +
                "                              this.$refs.jurisdiction.jurisdictionData = result;\n" +
                "                              this.$refs.jurisdiction.shareModal = true\n" +
                "                          }\n" +
                "                      }else{\n" +
                "                          this.$refs.jurisdiction.jurisdictionData.reportId=id\n" +
                "                          this.$refs.jurisdiction.shareModal = true\n" +
                "                      }\n" +
                "                    }\n" +
                "                })\n" +
                "            },\n" +
                "            // 获取缩略图的预览地址\n" +
                "            getThumbSrc(item){\n" +
                "                if(!item.thumb){\n" +
                "                    return \"\"+\"\"+\"/jmreport/desreport_/corelib/jiade.jpg\"\n" +
                "                }else{\n" +
                "                    if(item.thumb.indexOf('http')==0){\n" +
                "                        return item.thumb\n" +
                "                    }else{\n" +
                "                        return \"\"+\"\"+JM_VIEW_IMG_URL+\"/\"+item.thumb\n" +
                "                    }\n" +
                "                }\n" +
                "            }\n" +
                "        }\n" +
                "    })\n" +
                "</script>\n" +
                "<script>\n" +
                "var _hmt = _hmt || [];\n" +
                "(function() {\n" +
                "    var hm = document.createElement(\"script\");\n" +
                "    hm.type = 'text/javascript';\n" +
                "    hm.async = true;\n" +
                "    hm.src = \"https://hm.baidu.com/hm.js?5819d05c0869771ff6e6a81cdec5b2e8\";\n" +
                "    var s = document.getElementsByTagName(\"script\")[0];\n" +
                "    s.parentNode.insertBefore(hm, s);\n" +
                "})();\n" +
                "</script></body>\n" +
                "</html>\n" +
                "\n";
        String expr = "body.contains('jmreport') || body.contains('在线设计')";

        boolean result = evalBodyExpr(body, expr);
        System.out.println("匹配结果: " + result);
    }

    private static boolean evalBodyExpr(String body, String expr) {
        try {
            ScriptEngine engine = new org.codehaus.groovy.jsr223.GroovyScriptEngineFactory().getScriptEngine();
            engine.put("body", body);
            Object result = engine.eval(expr);
            return result instanceof Boolean && (Boolean) result;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
