# clj-pdf-template

A helper for creating a trifold duplex leaflet in pdf. It is not a generic app; it is created for a specific document layout. 

## Usage

### Command line
create the confidential info map in an edn file, then in the root directory, run the main via lein, specifying the location of the edn and chosing a filename and location for the pdf output, so that it isn't stored in the project and accidentally committed to the repo, e.g. `lein run pdf "/Users/username/my-confidential-content.edn" "/Users/username/output.pdf"` 

### API
start the server with `lein run api`

curl -X POST http://localhost:3001/api/pdf \
  -H "Content-Type: application/edn" \
  --data-binary @confidential-content.edn \
  --output test.pdf

Confidential Content (TBC)


## Development
Requires postgres db. Note that unit tests also use db, could be tagged with `^:integration`.  
Migrations are available in `resources/migrations` which could be used to set up first time. See `migratus` documentation and run in repl.

## License

Copyright © 2025 FIXME

This program and the accompanying materials are made available under the
terms of the Eclipse Public License 2.0 which is available at
http://www.eclipse.org/legal/epl-2.0.

This Source Code may also be made available under the following Secondary
Licenses when the conditions for such availability set forth in the Eclipse
Public License, v. 2.0 are satisfied: GNU General Public License as published by
the Free Software Foundation, either version 2 of the License, or (at your
option) any later version, with the GNU Classpath Exception which is available
at https://www.gnu.org/software/classpath/license.html.
