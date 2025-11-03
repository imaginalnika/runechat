(ns runechat.main
  (:require [hyperfiddle.electric3 :as e]
            [hyperfiddle.electric-dom3 :as dom :refer [props text On article header h1 h2 p section figure img blockquote ul li footer link div]]))

(e/defn Main [ring-request]
  (e/client
    (binding [dom/node js/document.body]
      (link (props {:rel "stylesheet" :href "/styles.css"}))
      (div ; mandatory wrapper for Electric node ordering
        (text "hello-ish-ish")))))

(defn electric-boot [ring-request]
  #?(:clj  (e/boot-server {} Main (e/server ring-request))  ; inject server-only ring-request
     :cljs (e/boot-client {} Main (e/server (e/amb)))))     ; symmetric – same arity – no-value hole in place of server-only ring-request
