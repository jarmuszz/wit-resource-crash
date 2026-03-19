run:
	wasmtime run -W function-references,gc,exceptions ./target/scala-2.13/foo-fastopt/main.wasm

clean:
	rm -r target

build: compileScala

compileScala: wasiDep
	sbt fastLinkJS

wasiDep: ./wit/world.wit
	wkg wit fetch --wit-dir ./wit/

.PHONY: compileScala build clean
